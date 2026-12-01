public class Consumidor implements Runnable {

    private final int id;
    private final Buffer buffer;

    public Consumidor(int id, Buffer buffer) {
        this.id = id;
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            while (true) {

                int item = buffer.retirar();

                if (item == -1) {
                    System.out.println(
                        "Consumidor " + id + " finalizado."
                    );
                    break;
                }

                System.out.println(
                    "Consumidor " + id + " consumiu: " + item
                );

                Thread.sleep(500);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                "Consumidor " + id + " interrompido.", e
            );
        }
    }
}
