import java.util.ArrayList;

class arrayLis {
    public static void main(String[] args) {
        ArrayList al=new ArrayList();
        al.add(1);
        al.add(2);
        al.add(3);
        al.add(4);
        al.add(5);
        al.add(6);
        al.add(7);
        al.add(8);
        al.add(9);
        System.out.println(al);
        if(al.contains(7)){
            al.remove(7);
        }
        System.out.println(al);
    }
}