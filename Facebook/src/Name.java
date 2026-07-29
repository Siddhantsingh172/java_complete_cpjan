public class Name {

    String firstName,Surname;
    public Name(String firstName, String Surname) {
        if(isValidName(firstName)){
            this.firstName = firstName;
        }else{
            System.out.println("Invalid first Name");
        }
        if(isValidName(Surname)){
            this.Surname = Surname;
        }else {
            System.out.println("Invalid surname");
        }
    }
    public static boolean isValidName(String name) {
        if(name.length() > 0) {
            for (int i = 0; i < name.length(); i++) {
                char ch = name.charAt(i);
                if (!(ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z')) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }



}
