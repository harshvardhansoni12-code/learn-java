import java.util.Arrays;
import java.util.HashMap;
public class fgh {
    public static void main(String[] args) {
        int[] arr = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        Arrays.sort(arr);
        int inc = 1;
        int total = 1;
        HashMap<Integer, Integer> mpp = new HashMap<>();
        for(int i=1; i<arr.length; i++){
            mpp.put(i , arr[i]-arr[i-1]);
        }


        for(int j=1; j<arr.length; j++){
           
            if(mpp.get(j) == 1){
                total += 1;
    
            }else if(mpp.get(j) == 0){
                continue;
            }else{
                total=1;
            }
        }
        // if(total>inc){
        //     inc = total;
        // }
        System.out.println(mpp); 
        System.out.println("Sum of increments: " + inc);

    }
}
