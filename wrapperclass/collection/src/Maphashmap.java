import java.util.HashMap;
import java.util.Map;

public class Maphashmap {
    static void main(String[] args) {
        Map<Integer,String> map=new HashMap<Integer,String>();
        map.put(1,"Siddhant");
        map.put(2,"Rahul");
        map.put(3,"Madhav");
        //map.remove(1);
        System.out.println( map);
        System.out.println(map.get(1));
        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("Siddhant"));
        System.out.println(map.hashCode());
        System.out.println(map.size());
        System.out.println(map.isEmpty());
        System.out.println(map.values());
        System.out.println(map.keySet());
        System.out.println(map.entrySet());
        System.out.println(map.values());

        for(int i=1;i<=map.size();i++){
            System.out.println(map.get(i));
        }




    }
}
