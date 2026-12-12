import java.util.Stack;

public class Asteroid{
    public static void main(String[] args){
        int[] ast = {3,5,-6,2,-1,4};
        int n=ast.length;
        Stack<Integer> stk = new Stack<>();

        for(int i=0; i<n; i++){
            boolean alive = true;
            while(!stk.empty() && ast[i]<0){
                
            }

            if(alive){
                stk.push(ast[i]);
            }
           
        }

        System.out.println(stk);
    }
}