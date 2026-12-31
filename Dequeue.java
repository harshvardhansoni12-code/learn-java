import java.util.ArrayDeque;
import java.util.Deque;

public class Dequeue {
    public static void main(String[] args){
        Deque<Integer> dq=new ArrayDeque<>();

        dq.add(1);

        dq.addFirst(2);// add at the front
        dq.addFirst(7);
        dq.addFirst(4);
        dq.removeFirst();
        dq.addLast(5);
        dq.addLast(3);
        System.out.println(dq);

        dq.removeFirst();
        System.out.println(dq);
        dq.removeLast();
        System.out.println(dq);
    }
}
