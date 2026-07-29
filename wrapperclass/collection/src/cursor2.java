import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class cursor2 {
    static void main(String[] args) {
        List<String> l=new ArrayList<String>();
        l.add("Siddhant");
        l.add("Aman");
        l.add("sanat");
        l.add("madhav");
        l.add("Rahul");
        l.add("Sachin");
        Iterator<String> i=l.iterator();
        while(i.hasNext()){
            String s=i.next();
        }
    }
}
