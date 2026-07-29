import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        Employees e=new Employees("Siddhant",21);
        Student1 s=new Student1("rah",90,21);
        book b=new book("physics",2000);
        laptop l=new laptop("Asus",20000);

       List<Object> str=new ArrayList<>();
       str.add(e);
       str.add(s);
       str.add(b);
       str.add(l);
       for(Object o:str){
           System.out.println(o);
       }


        //st



    }
}
