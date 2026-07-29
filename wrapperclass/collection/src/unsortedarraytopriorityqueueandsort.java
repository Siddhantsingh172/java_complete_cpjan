import java.util.PriorityQueue;

public class unsortedarraytopriorityqueueandsort {
    static void main(String[] args) {
        int arr[]={67,56,45,87,90,77};
        PriorityQueue<Integer> pq=new PriorityQueue<>();

        for(int i=0;i<arr.length;i++)
            pq.offer(arr[i]);
        System.out.println(pq);
        while(!pq.isEmpty())
        {
            int arr1 =pq.poll();
            System.out.print(arr1+" ");

        }
    }

}
