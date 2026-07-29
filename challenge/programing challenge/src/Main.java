

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Name n1 = new Name("Siddhant");
        n1.display();

        System.out.println();

        Name n2 = new Name("Siddhant", "Singh");
        n2.display();

        System.out.println();

        Name n3 = new Name("Siddhant", "kumar", "Singh");
        n3.display();

        Password p = new Password();

        System.out.println("Password must contain:");
        System.out.println("1 Uppercase, 1 Lowercase, 1 Digit,1 Special character,Minimum 4 And Maxium 13 characters");


        System.out.print("Enter Password: ");
        String userPassword = sc.nextLine();

        p.createPassword(userPassword);
    }
}