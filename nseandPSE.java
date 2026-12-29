import java.util.Stack;
import java.util.Arrays;
public class nseandPSE {
    public static void main(String[] args){
       int[] s= {2,1,5,6,2,3};
       int n=s.length;
       int[] nse=new int[n];
       int[] pse=new int[n];
       Stack<int[]> stk=new Stack<>();
       int i=n-1;
       int j=0;

       int maxArea=0;
    //    while(i>=0){//next smaller element
    //     while(!stk.empty() && stk.peek()[0]>=s[i]){
    //       stk.pop();   
    //     }

    //     if(stk.empty()){
    //         nse[i]=n;
    //     }else{
    //         nse[i]=stk.peek()[1];
    //     }

    //     stk.push(new int[]{s[i],i});
    //     i--;
    //    }

    //    System.out.println( Arrays.toString(nse));

       while(j<n){//previous smaller element
         while(!stk.empty() && stk.peek()[0]>=s[j]){
          stk.pop();   
        }

        if(stk.empty()){
            pse[j]=-1;
        }else{
            pse[j]=stk.peek()[1];
        }
        stk.push(new int[]{s[j],j});
        j++;
       }
       System.out.println( Arrays.toString(pse));
       for(int k=0; k<s.length; k++){
        maxArea = Math.max(maxArea ,s[k]*(nse[k]-pse[k]-1));
       }

       System.out.println(maxArea);
    }
}
