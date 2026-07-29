

class Name {

    String firstName, middleName, lastName;

    Name(String firstName) {
        this.firstName = format(firstName);
    }

    Name(String firstName, String lastName) {
        this(firstName);
        this.lastName = format(lastName);
    }

    Name(String firstName, String middleName, String lastName) {
        this(firstName, lastName);
        this.middleName = format(middleName);
    }


    private String format(String word) {
        if (word == null || word.isEmpty()) {
            return word;
        }
        return word.substring(0, 1).toUpperCase() + word.substring(1);
    }

    void display() {
        String fullName;
        System.out.println("First Name : " + firstName);
        fullName=firstName;
        if (middleName != null) {
            System.out.println("Middle Name: " + middleName);
            fullName+=" "+middleName;
        }else {
            fullName+="";
        }

        if (lastName != null) {
            System.out.println("Last Name  : " + lastName);
            fullName+=" "+lastName;
        }else {
            fullName+="";
        }
        System.out.println("Full Name: "+fullName);
    }
}