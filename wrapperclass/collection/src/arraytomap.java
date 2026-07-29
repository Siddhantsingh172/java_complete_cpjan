import java.util.HashMap;
import java.util.Map;

public class arraytomap {
    static void main(String[] args) {

        int[] arr= {34,5,4,64,3,4,5,6,3,65};

        Map<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<arr.length;i++) {
            m.put(arr[i], m.getOrDefault(arr[i],0) + 1);
        }
        System.out.println(m);

    }
}
