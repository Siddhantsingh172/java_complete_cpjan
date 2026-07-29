public class Parents {
    String fatherName;
    String motherName;
    Parents(String fatherName, String motherName) {
        this.fatherName = fatherName;
        this.motherName = motherName;
    }

    public Parents() {
    }

    public void  displayParents() {
        System.out.println("Father Name: "+fatherName);
        System.out.println("Mother Name: "+motherName);
    }
}
