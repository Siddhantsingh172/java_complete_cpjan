import java.util.ArrayList;

public class Studentdetails{
   
    static void main(String[] args) {
        ArrayList<student> stu = new ArrayList<student>();
        student s1 = new student("Siddhant",20,12214640);
        student s2 = new student("Sanat",21,12214340);
        student s3 = new student("Rahul",19,12215440);
        student  s4 = new student("madhav",21,12217640);
        student s5 = new student("Sachin",22,12214320);
        System.out.println(s1.toString());
//        stu.add(s1);
//        stu.add(s2);
//        stu.add(s3);
//        stu.add(s4);
//        stu.add(s5);
//        System.out.println(stu);
//        for(int j=0;j<stu.size();j++){
//            //System.out.println(stu.get(j));
//            //System.out.println(stu.get(j).getAge());
//            //System.out.println(stu.get(j).getId());
//            if(stu.get(j).getName().equals("Sanat")){
//                System.out.println("Found detail");
//                stu.remove(j);
//                break;
//            }
//        }
//        System.out.println(stu);
//




    }

}
