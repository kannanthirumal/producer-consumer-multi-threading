import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;

public class Consumer implements Runnable {
    ConcurrentLinkedQueue<Tshirt> queue;
    Semaphore consumerToken;
    Semaphore producerToken;

    public Consumer(ConcurrentLinkedQueue<Tshirt> queue, Semaphore producerToken, Semaphore consumerToken) {
        this.queue = queue;
        this.consumerToken = consumerToken;
        this.producerToken = producerToken;
    }

    @Override
    public void run() {

        while (true) {
            try {
                consumerToken.acquire();

                System.out.println("Consumer is consuming: " + queue.size());
                queue.poll();
                producerToken.release();
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
