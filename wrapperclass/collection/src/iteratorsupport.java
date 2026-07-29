import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class iteratorsupport {
    static void main(String[] args) {
        List<String> l=new ArrayList<String>();
        l.add("Siddhant");
        l.add("Aman");
        l.add("sanat");
        //ListIterator<String> li=l.listIterator();
        Iterator<String> li=l.iterator();
        System.out.println(li.next());
        //System.out.println(li.nextIndex());
        //System.out.println(li.previousIndex());
        System.out.println(li.hasNext());



    }
}
