
import java.util.concurrent.CountDownLatch;

public class TesteFilaVazia {

    public static void main(String[] args) throws InterruptedException {

        Buffer buffer = new Buffer(2);

        System.out.println("Fila criada e vazia.");

        CountDownLatch tentativa = new CountDownLatch(1);

        Thread consumidor = new Thread(() -> {
            try {
                tentativa.countDown();

                System.out.println("Consumidor tentando retirar um item...");

                int item = buffer.retirar();

                System.out.println("Consumidor retirou: " + item);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        consumidor.start();

        tentativa.await();
        Thread.sleep(500);

        System.out.println("Consumidor ainda aguardando: "
                + consumidor.isAlive());

        // Insere um item para liberar o consumidor
        System.out.println("Produtor inserindo o item 10.");
        buffer.inserir(10);

        consumidor.join();

        System.out.println("Teste de fila vazia concluido!");
    }
}
