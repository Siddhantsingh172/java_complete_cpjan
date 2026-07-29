public class checkeverything {
    static void main(String[] args) {
        String str = "Java Capgimini 12Lpa !!!!!!!";

        int letter = 0;
        int digit = 0;
        int space = 0;
        int special = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isAlphabetic(ch)) {
                letter++;
            } else if (Character.isDigit(ch)) {
                digit++;
            } else if (Character.isSpaceChar(ch)) {
                space++;
            } else {
                special++;
            }
        }
        System.out.println("Letter :" + letter);
        System.out.println("Digit :" + digit);
        System.out.println("Space :" + space);
        System.out.println("Special :" + special);
    }
}
