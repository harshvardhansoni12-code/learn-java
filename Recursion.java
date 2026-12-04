import java.util.Arrays;

public class Recursion{
    public static void main(String[] args){
        int[] arr ={1,2,3,4,5};
        int arr1[] = new int[3]; 
        System.arraycopy(arr, 0, arr1, 0, 3);
        System.out.println(Arrays.toString(arr));
    }
}