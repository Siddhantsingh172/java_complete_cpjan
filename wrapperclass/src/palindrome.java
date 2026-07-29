import java.util.Scanner;

public class palindrome{
    public static String isPalindrome(int num){
        return Integer.parseInt(new StringBuilder(num+"").reverse().toString())==num ?"palindrome": "not palindrome";
    }
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(isPalindrome(input.nextInt()));



    }

}
