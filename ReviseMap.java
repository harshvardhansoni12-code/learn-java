import java.util.HashMap;

public class ReviseMap {
    public static void main(String[] args){
        HashMap<Integer, String> mpp = new HashMap<>();
        mpp.put(1,"one");
        mpp.put(2,"two");
        mpp.put(3,"three");
        mpp.put(4,"four");
        mpp.put(5,"four");
        System.out.println(mpp);
        System.out.println(mpp.get(2)); // return value when we provide key
    
        System.out.println(mpp.containsKey(1));// return boolean
        System.out.println(mpp.containsValue("four")); // return boolean
        System.out.println(mpp.keySet());
        System.out.println(mpp.values());
    
    
    
    
    
    
    }
}
