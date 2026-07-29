import java.util.ArrayList;
import java.util.Arrays;

public class convertarrytoarraylist {
    static void main(String[] args) {
        int a[]={1,2,3,4,5,6};
        ArrayList a1=new ArrayList();
        for(int i=0;i<a.length;i++){
            a1.add(a[i]);
        }
        System.out.println(a1);
    }
}
