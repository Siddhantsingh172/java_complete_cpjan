public class Student {
    static String collegeName="LPU";
    String studentName;
    int id;
    String gender;
    double marks;

    public Student() {

    }

    public static void main(String[] args){
        Student student1=new Student();
        Student student2=new Student();
        Student student3=new Student();
        Student student4=new Student();
        Student student5=new Student();

        student1.studentName="Siddhant";
        student1.id=1234;
        student1.gender="male";
        student1.marks=90;

        student2.studentName="rahul";
        student2.id=12345;
        student2.gender="male";
        student2.marks=95;

        student3.studentName="harsh";
        student3.id=1274;
        student3.gender="male";
        student3.marks=87;

        student4.studentName="sachin";
        student4.id=1264;
        student4.gender="male";
        student4.marks=76;

        student5.studentName="ankit";
        student5.id=1456;
        student5.gender="male";
        student5.marks=81;

        System.out.println(student1.studentName);
        System.out.println(student1.id);
        System.out.println(student1.gender);
        System.out.println(student1.marks);



        System.out.println(student2.studentName);
        System.out.println(student2.id);
        System.out.println(student2.gender);
        System.out.println(student2.marks);




        System.out.println(student3.studentName);
        System.out.println(student3.id);
        System.out.println(student3.gender);
        System.out.println(student3.marks);


        System.out.println(student4.studentName);
        System.out.println(student4.id);
        System.out.println(student4.gender);
        System.out.println(student4.marks);

        System.out.println(student5.studentName);
        System.out.println(student5.id);
        System.out.println(student5.gender);
        System.out.println(student5.marks);


    }
}
