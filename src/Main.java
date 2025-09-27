import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        System.out.println("Program execution started");

        ConcurrentLinkedQueue<Tshirt> queue = new ConcurrentLinkedQueue<>();

        Semaphore producerToken = new Semaphore(5);
        Semaphore consumerToken = new Semaphore(0);

        //producer threads
        Thread p1 = new Thread(new Producer(queue, producerToken, consumerToken));
        Thread p2 = new Thread(new Producer(queue, producerToken, consumerToken));
        Thread p3 = new Thread(new Producer(queue, producerToken, consumerToken));
        Thread p4 = new Thread(new Producer(queue, producerToken, consumerToken));
        Thread p5 = new Thread(new Producer(queue, producerToken, consumerToken));

        //consumer threads
        Thread c1 = new Thread(new Consumer(queue, producerToken, consumerToken));
        Thread c2 = new Thread(new Consumer(queue, producerToken, consumerToken));
        Thread c3 = new Thread(new Consumer(queue, producerToken, consumerToken));
        Thread c4 = new Thread(new Consumer(queue, producerToken, consumerToken));
        Thread c5 = new Thread(new Consumer(queue, producerToken, consumerToken));
        Thread c6 = new Thread(new Consumer(queue, producerToken, consumerToken));
        Thread c7 = new Thread(new Consumer(queue, producerToken, consumerToken));

        p1.start();
        p2.start();
//        p3.start();
//        p4.start();
//        p5.start();

        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();
        c6.start();
        c7.start();
    }
}
