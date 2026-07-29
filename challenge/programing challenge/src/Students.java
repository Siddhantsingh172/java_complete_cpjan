import java.util.Scanner;
public class Students {
    static String collegeName="LPU";
    String studentName;
    int id;
    String gender;
    double marks;

    public static void main(String[] args){


        Scanner sc=new Scanner(System.in);
        System.out.println("total number of student");
        int n=sc.nextInt();



        for(int i=0;i<n;i++) {
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            int id = sc.nextInt();
            String gender=sc.nextLine();
            double marks=sc.nextDouble();

        }

    }
}
