import java.util.PriorityQueue;

public class priorityqueue {
    static void main(String[] args) {
        PriorityQueue<String> pq = new PriorityQueue<String>();
        pq.offer("Ayush");
        pq.offer("Bash");
        pq.offer("ashwin");
        pq.offer("Ashwin");
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());

    }
}
