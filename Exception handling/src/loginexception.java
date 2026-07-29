import java.util.Scanner;

public class loginexception {

    public static void login(String username,String password) throws InvalidUserNameOrPassword
    {
        if(username.equals("admin") && password.equals("1294"))
        {
            System.out.println("Welcome Admin");
        }else
        {
            throw new InvalidUserNameOrPassword("Invalid username or password");

        }
    }
    public static void main(String[] args) {

Scanner sc = new Scanner(System.in);
        try{
        login(sc.next(),sc.next());

        }catch(Exception e){
            System.out.println(e.getMessage());
        }





    }
}
