public class ArraySubarray {
    public static void main(String[] args){
        int[] arr = {3,1,2,4};
        for(int i=0; i<arr.length;i++){
            for(int j=i; j<arr.length;j++){
                for(int k=i; k<j+1; k++){
                    System.out.print(arr[k]+" ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
