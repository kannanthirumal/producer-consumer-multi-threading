import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;

public class Producer implements Runnable {
    ConcurrentLinkedQueue<Tshirt> queue;
    Semaphore producerToken;
    Semaphore consumerToken;

    public Producer(ConcurrentLinkedQueue<Tshirt> queue, Semaphore producerToken, Semaphore consumerToken) {
        this.queue = queue;
        this.producerToken = producerToken;
        this.consumerToken = consumerToken;
    }

    @Override
    public void run() {

        while (true) {
            try {
                producerToken.acquire();

                System.out.println("Producer is producing: " + queue.size());
                queue.offer(new Tshirt());
                consumerToken.release();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}

