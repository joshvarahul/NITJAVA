import java.util.PriorityQueue;
public class HeapEx{
        PriorityQueue<Integer> max=new PriorityQueue<>(collections.reverseOrder());
        max.add(50);
        max.add(20);
        max.add(40);
        max.add(30);
        max.add(10);
        System.out.println(max.peek());
        System.out.println(max);
        System.out.println(max.poll());
        System.out.println(max);

        PriorityQueue<Integer> min=new PriorityQueue<>();
        min.add(50);
        min.add(20);
        min.add(40);
        min.add(30);
        min.add(10);
        System.out.println(min.peek());
        System.out.println(min);
        

}
