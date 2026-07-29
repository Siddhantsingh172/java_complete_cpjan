public class Student1 {
    String name;
    int marks;
    int age;
    Student1(String name, int marks, int age) {
        this.name = name;
        this.marks = marks;
        this.age = age;
    }
    public String toString() {
        return "name:"+name+",age:"+age+",marks:"+marks;
    }
}
