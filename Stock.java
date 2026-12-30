import java.util.Stack;

public class Stock{
    public static void main(String[] args){

        int[] arr = {7, 2, 1, 3, 3, 1, 8};
        int n= arr.length;

        int maxC=0;
        for(int i=0; i<n; i++){
            int j=i;
            int count=0;

            while(j>=0){
                if(arr[j]<=arr[i]){
                    count++;
                    maxC=Math.max(count, maxC);
                }else{
                    break;
                }
                j--;
            }
            maxC=Math.max(count, maxC);

        }

        System.out.println(maxC);

    }
}

//