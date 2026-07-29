import java.util.LinkedList;

public class queueusinglinkedlist {
    static void main(String[] args) {
        LinkedList<String> ll = new LinkedList<String>();
        ll.offer("Siddhant");
        ll.offer("Rahul");
        ll.offer("Madhav");
        System.out.println(ll);
        System.out.println(ll.poll());
        System.out.println(ll.peekFirst());
        System.out.println(ll);
    }
}
