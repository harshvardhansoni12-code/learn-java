// import java.util.Arrays;

public class Recursion{
public static void main(String[] args){
        System.out.println(f(13));
    
}
static int f(int n){
    System.out.println(f(n));
    if(n < 2){
       return n;    
    }
     return f(n-1) + f(n-2);
    
    }
}