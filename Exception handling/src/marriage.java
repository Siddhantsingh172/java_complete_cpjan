import java.util.Scanner;

//import java.utul.*;
public class marriage{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        System.out.println("Please enter your age: ");
        int age = input.nextInt();
        System.out.println("Please enter your salary: ");
        double salary = input.nextDouble();
        if(age>20 && age<35){
            if(salary>35000){
                System.out.println("Eligible for marriage");
            }else{
                System.out.println("Salary is too low");
                System.exit(0);
            }
        }else{
            System.out.println("Not eligible for marriage");
        }
    }
}