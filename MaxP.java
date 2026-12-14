public class MaxP {
    public static void main(String[] args){
        int k=4;
        int[] arr ={6,2,3,4,7,2,1,7,1};
        int n = arr.length;
        int sum=0;
        int temp=0;
        for(int i=0; i<k; i++){
            temp =temp+arr[i];
        }

        int j=k-1;
        int l=n-1;
        
        while(j>=0){
            temp = temp-arr[j];
            temp = temp + arr[l];
            l--;
            j--;

            if(temp > sum){
                sum =temp;
            }
        }

        System.out.println(sum);


    }
}
