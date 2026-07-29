import java.util.Arrays;

public class stud {

    static String collegeName="LPU";
    String studentName;
    int id;
    String gender;
    double marks;
    public stud(String studentName,int id,String gender,double marks){
        this.studentName=studentName;
        this.id=id;
        this.gender=gender;
        this.marks=marks;
    }

    static void main(String[] args) {
        stud s=new stud("Siddhant", 1234,"male",78);
        stud su =new stud("rahul", 1254,"male",79);
        System.out.println(s.studentName);
        System.out.println(su.studentName);


    }
}
