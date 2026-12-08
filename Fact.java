public class Fact {
    public static void main(String[] args){

        int ans = fact(5);
        System.out.println(ans);
    }
    // factorial problem in Recursion
    static int fact(int n){
        
        if(n==0){
            return 1;
        }
        return n * fact(n-1); // recursive call 
    }
}
