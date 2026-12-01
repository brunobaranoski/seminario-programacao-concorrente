public class Produtor implements Runnable {

    private final int id;
    private final Buffer buffer;
    private final int quantidade;

    public Produtor(int id, Buffer buffer, int quantidade) {
        this.id = id;
        this.buffer = buffer;
        this.quantidade = quantidade;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= quantidade; i++) {

                int item = (id - 1) * quantidade + i;

                buffer.inserir(item);

                System.out.println(
                    "Produtor " + id + " produziu: " + item
                );

                Thread.sleep(200);
            }

            System.out.println(
                "Produtor " + id + " finalizou a producao."
            );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                "Produtor " + id + " interrompido.", e
            );
        }
    }
}