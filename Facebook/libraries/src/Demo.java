public class Demo {

    public boolean brand;
    int id=1224640;
    int count=0;
    Demo(int id, int count) {
        this.id = id;
        this.count = count;
    }
    @Override
    public int hashCode(){
        return id++;
        //return id+count;
    }
    public static void main(String[] args) {
        Demo demo = new Demo(1224640, 50);
        for(int i=0;i<demo.count;i++){
            System.out.println(demo.hashCode());
        }
    }
}
