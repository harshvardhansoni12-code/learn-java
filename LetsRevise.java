import java.util.ArrayList;

public class LetsRevise {
    public static void main(String[] args){

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(4);
        list.add(3);
        list.add(8);
        list.add(7);
        list.add(5);
        list.add(0);

        System.out.println(list);
        list.set(0,2); // (index, value) 0th index will be replaced by 2
        System.out.println(list);
        list.remove(1); // 1st index will be removed
        
                System.out.println(list);
                System.out.println(list.contains(1)); //returns boolean
    }
}
