import java.util.*;

public class Test {
    public static void main(String[] args) {
       PriorityQueue<Integer> pq=new PriorityQueue<>();
        pq.add(30);
        pq.add(10);
        pq.add(20);
        pq.add(50);
        pq.add(40);
        System.out.println("ppp "+pq.peek()); //used to get the least value
        pq.remove(40);
        System.out.println(pq);
    }
}
