public class Rec1{
    public static void main(String[] args){
        printN(5);
        
    }
    static void printN(int n){
        if(n<1){
            return;
        }
        System.out.println(n);
        printN(n-1);
        

    }
}