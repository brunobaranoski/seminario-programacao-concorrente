import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ArrayBlockingQueue;

public class Buffer {

    private final BlockingQueue<Integer> fila;

    public Buffer(int capacidade) {
        this.fila = new ArrayBlockingQueue<>(capacidade);
    }

    public void inserir(int item) throws InterruptedException {
        fila.put(item);
    }

    public int retirar() throws InterruptedException {
        return fila.take();
    }
}