import java.util.Scanner;

public class Arthmeticexc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter a value");
        int a = input.nextInt();
        System.out.println("enter a value");
        int b = input.nextInt();
         try {
             int div=a/b;
             System.out.println(div);
         }
         catch(ArithmeticException e){
             System.out.println("cannot divide by zero"+e);
         }
    }
}
