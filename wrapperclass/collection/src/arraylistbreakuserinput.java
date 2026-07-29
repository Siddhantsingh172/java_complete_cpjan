import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class arraylistbreakuserinput {
    public static void main(String[] args) {
        List l=new ArrayList();
        Scanner sc=new Scanner(System.in);
        System.out.println("ifyou want tostop enter-1");
        while(true){
            System.out.println("enter the value");
            int n=sc.nextInt();
            if(n==-1){
                break;
            }
            l.add(n);
        }

        System.out.println(l);

    }
}
