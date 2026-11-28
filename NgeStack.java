 import java.util.Stack;
 import java.util.Arrays;
public class NgeStack{
public static void main(String[] args){

   Stack<Integer> st = new Stack<>();

    int arr[] = {4,12,5,3,1,2,5,3,1,2,4,6};

    int n= arr.length;

    int[] nge = new int[n];
    // System.out.println(n);
    for(int i=n-1; i>=0; i--){
    while(!st.empty() && st.peek() <=arr[i]){
    st.pop();
    }

    if(st.empty()){
        nge[i]=-1;
    }else{
        nge[i]=st.peek();
    }
    st.push(arr[i]);
    }
  System.out.println(Arrays.toString(nge));
}
} 