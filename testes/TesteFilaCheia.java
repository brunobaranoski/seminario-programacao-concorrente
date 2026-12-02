
import java.util.concurrent.CountDownLatch;

public class TesteFilaCheia {

    public static void main(String[] args) throws InterruptedException {

        Buffer buffer = new Buffer(2);

        // Preenche a fila
        buffer.inserir(1);
        buffer.inserir(2);

        System.out.println("Fila preenchida com 2 itens.");

        CountDownLatch tentativa = new CountDownLatch(1);

        Thread produtor = new Thread(() -> {
            try {
                tentativa.countDown();

                System.out.println("Produtor tentando inserir o item 3...");
                buffer.inserir(3);

                System.out.println("Item 3 inserido!");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        produtor.start();

        tentativa.await();
        Thread.sleep(500);

        System.out.println("Produtor ainda aguardando: "
                + produtor.isAlive());

        // Libera espaço na fila
        System.out.println("Consumidor retirando: " + buffer.retirar());

        produtor.join();

        System.out.println("Teste de fila cheia concluido!");
    }
}
