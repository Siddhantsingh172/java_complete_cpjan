import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class cursorlistiterator {
   public  void main(String[] args) {
        List<String> l=new ArrayList<String>();
        l.add("Siddhant");
        l.add("Aman");
        l.add("sanat");
        l.add("madhav");
        l.add("Rahul");
        l.add("Sachin");
        ListIterator<String> li=l.listIterator();
        System.out.println(li.next());
        System.out.println(li.previous());
        System.out.println(li.hasNext());
        System.out.println(li.hasPrevious());
        System.out.println(li.nextIndex());
        System.out.println(li.previousIndex());
        li.remove();
        System.out.println(li);
   }
}
