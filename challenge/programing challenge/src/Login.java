import java.util.Scanner;

public class Login {

    private String username;
    private String password;

    // Constructor
    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Getter
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // Setter
    public void setPassword(String newPassword) {
        this.password = newPassword;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Login user = new Login("Siddhant", "@sidd2345");

        int attempt = 0;
        boolean success = false;

        // Login attempts
        while (attempt < 3) {
            System.out.print("Enter username: ");
            String u = sc.next();

            System.out.print("Enter password: ");
            String p = sc.next();

            if (u.equals(user.getUsername()) && p.equals(user.getPassword())) {
                System.out.println(" Login successful");
                success = true;
                break;
            } else {
                attempt++;
                System.out.println(" Invalid username or password");
            }
        }

        // Forgot password
        if (!success) {
            System.out.print("Forgot password? (yes/no): ");
            String choice = sc.next();

            if (choice.equalsIgnoreCase("yes")) {
                System.out.print("Enter new password: ");
                user.setPassword(sc.next());

                System.out.println(" Password changed successfully");

                System.out.print("Login again - Enter password: ");
                if (sc.next().equals(user.getPassword())) {
                    System.out.println(" Login successful");
                } else {
                    System.out.println("Login failed");
                }
            }
        }
    }
}
