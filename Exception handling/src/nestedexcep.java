import java.util.Scanner;

public class nestedexcep {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter a value");
        int a = input.nextInt();
        System.out.println("enter a value");
        int b = input.nextInt();
        try {
            try {
                int[] arr = {10, 20};
                System.out.println(arr[5]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid array index!");
            }

            int div=a/b;
            System.out.println(div);
        }
        catch(ArithmeticException e){
            System.out.println("cannot divide by zero"+e);
        }finally {
            input.close();
        }
    }
}
