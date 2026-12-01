import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

public class Main {

    public static void main(String[] args) {

        Buffer buffer = new Buffer(5);

        ExecutorService executor =
            Executors.newFixedThreadPool(4);

        System.out.println("Iniciando produtor-consumidor...\n");

        try {
            // Submissao dos produtores
            Future<?> p1 = executor.submit(
                new Produtor(1, buffer, 10)
            );

            Future<?> p2 = executor.submit(
                new Produtor(2, buffer, 10)
            );

            // Submissao dos consumidores
            Future<?> c1 = executor.submit(
                new Consumidor(1, buffer)
            );

            Future<?> c2 = executor.submit(
                new Consumidor(2, buffer)
            );

            // Aguarda a conclusao dos produtores
            p1.get(30, TimeUnit.SECONDS);
            p2.get(30, TimeUnit.SECONDS);

            // Envia os sinais de encerramento
            buffer.inserir(-1);
            buffer.inserir(-1);

            // Aguarda a conclusao dos consumidores
            c1.get(30, TimeUnit.SECONDS);
            c2.get(30, TimeUnit.SECONDS);

            System.out.println(
                "\nTodas as tarefas foram concluidas!"
            );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Execucao interrompida.");
            executor.shutdownNow();

        } catch (ExecutionException | TimeoutException e) {
            System.err.println("Falha na execucao: " + e);
            executor.shutdownNow();

        } finally {
            executor.shutdown();

            try {
                if (!executor.awaitTermination(
                        5, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
    }
}