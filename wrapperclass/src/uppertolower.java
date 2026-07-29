import java.util.Scanner;

public class uppertolower {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String str = input.nextLine();
        char ch =  str.charAt(0);
        if(Character.isAlphabetic(ch) && Character.isLowerCase(ch)){
            System.out.print(ch);
        }
    }
}
