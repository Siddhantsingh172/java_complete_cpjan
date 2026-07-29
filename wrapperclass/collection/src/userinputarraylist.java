import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class userinputarraylist {
    public static void main(String[] args) {
        List l=new ArrayList();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the userinputarraylist");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            int val=sc.nextInt();
            l.add(val);
        }
        System.out.println(l);

    }
}
