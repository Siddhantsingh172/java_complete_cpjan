public class Employees {
    String name;
    int age;
    Employees(String  name,int age){
        this.name=name;
        this.age=age;

    }
    public String toString(){
        System.out.print("Employees name:"+name);
        System.out.print("Employees age:"+age);
        return null;
    }

}
