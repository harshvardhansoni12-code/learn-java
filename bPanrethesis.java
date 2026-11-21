import java.util.Stack;

public class bPanrethesis {
    public static void main(String[] args){

        String s="()[{}(])";
        Stack<Character> stk = new Stack<>();
        for(int i=0; i<s.length();i++){
            if(s.charAt(i) == '(' || s.charAt(i) == '[' || s.charAt(i) == '{'){
                stk.push(s.charAt(i));
                continue;
            }

            if (stk.empty()) {
                System.out.println("unbalanced");
                return;
            }

            Character top = stk.peek();
            if(top == '(' && s.charAt(i)==')'){
                stk.pop();

            }
            else if(top == '[' && s.charAt(i)==']'){
                stk.pop();
            }
            else if(top == '{' && s.charAt(i)=='}'){
                stk.pop();
            }
            else{
        }
         if (stk.empty()) {
            System.out.println("balanced");
        }
        else {
            System.out.println("unbalanced");
        }
        return;
        // System.out.println(stk);
        // System.out.println(stk.peek());
        // if(stk.empty()){
        //     System.out.println("Stack is empty");
        // }else{
        //     System.out.println("Stack is non-empty");
        // }

        // System.out.println(stk.pop());
        //System.out.println(stk);
        
    }
    }}
