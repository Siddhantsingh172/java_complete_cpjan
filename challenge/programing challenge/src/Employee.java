import java.util.Scanner;

public class Employee {

    String first;
    String middle;
    String last;
    String fullName;

    // Constructor: only first name
    public Employee(String first) {
        this.first = first;
        this.fullName = first;
    }

    // Constructor: first + last
    public Employee(String first, String last) {
        this.first = first;
        this.last = last;
        this.fullName = first + " " + last;
    }

    // Constructor: first + middle + last
    public Employee(String first, String middle, String last) {
        this.first = first;
        this.middle = middle;
        this.last = last;
        this.fullName = first + " " + middle + " " + last;
    }

    // Method to print full name
    public void printName() {
        System.out.println("Employee Full Name: " + fullName);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first name:");
        String first = sc.next();




        System.out.println("Do you have a middle name? (Yes/No)");
        String mresponse = sc.next();
        String middle = null;
        if (mresponse.equalsIgnoreCase("Yes")) {
            System.out.println("Enter middle name:");
            middle = sc.next();
        }

        System.out.println("Do you have a last name? (Yes/No)");
        String lresponse = sc.next();
        String last = null;
        if (lresponse.equalsIgnoreCase("Yes")) {
            System.out.println("Enter last name:");
            last = sc.next();
        }

        Employee employee;

        if (middle == null && last == null) {
            employee = new Employee(first);
        } else if (middle == null) {
            employee = new Employee(first, last);
        } else {
            employee = new Employee(first, middle, last);
        }

        employee.printName();
    }
}
