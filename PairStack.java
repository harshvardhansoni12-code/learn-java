import java.util.Stack;
public class PairStack {
    static class Pair {
        int val;
        int mini;

        Pair(int val, int mini) {
            this.val = val;
            this.mini = mini;
        }

        @Override
        public String toString() {
            return "(" + val + "," + mini + ")";
        }
    }

    private static Stack<Pair> st = new Stack<>();

    static void push(int val) {
        int mini = st.isEmpty() ? val : Math.min(val, st.peek().mini);
        st.push(new Pair(val, mini));
    }

    // getMin
    static int getMin() {
        if (st.isEmpty()) {
            return  -1;
        }
        return st.peek().mini;
    }

    // pop
    static void pop() {
        if (!st.isEmpty()) {
            st.pop();
        }
    }

    public static void main(String[] args) {
        push(15);
        push(3);
        push(10);
       // System.out.println(getMin());
        push(12);
        push(1);
        System.out.println(getMin());
         System.out.println(st.peek());
         pop();
           System.out.println(getMin());
         System.out.println(st.peek());
    }
}
