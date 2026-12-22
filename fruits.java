
import java.util.HashSet;

public class fruits {
    public static void main(String[] args) {

        int[] Fruits = {3,3,3,1,2,1,1,2,3,3,4};

        int maxLen=0;
        int n = Fruits.length;
        for(int i=0; i<n; i++){
            HashSet<Integer> set = new HashSet<>();
            for(int j=i; j<n; j++){
               set.add(Fruits[j]);

               if(set.size()<=2){
                maxLen= Math.max(j-i+1,maxLen);
               }else{
                break;
               }
            }
        }

        System.out.println(maxLen);
}
}