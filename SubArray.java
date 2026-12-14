public class SubArray{
    public static void main(String[] args){
        int[] arr = {3, 1, 2, 1, 1, 1};
        int l=0;
        int r=0;
        int n=arr.length;
        int sum=0;
        int tar=5;
        int len=0;

        int temp=0;
        //
        while(r<n){
            sum +=arr[r];

            while(sum > tar){
                sum = sum - arr[l];
                temp=0;
                l++;
            }

            temp = r - l + 1;

            len = Math.max(temp,len);

            r++;
        }
        System.err.println(len);
    }
}