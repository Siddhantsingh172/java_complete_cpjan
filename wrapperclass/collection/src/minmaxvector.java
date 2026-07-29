import java.util.*;

public class minmaxvector {
    static void main(String[] args) {
        int arr[]={1,9,4,7,2,3};
        //Arrays.sort(arr);
        Vector v = new Vector();
        for(int i=0;i<arr.length;i++){
            v.add(arr[i]);
        }
        Collections.sort(v);
        System.out.println(v);
        System.out.println("max element :"+v.firstElement());
        System.out.println("min element :"+v.lastElement());


    }
}
