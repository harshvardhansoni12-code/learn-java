public class RecRev {
    // printing numbers in reverse
    public static void main(String[] args){

       
    }

    static void printRev(int n){
        if( n < 1){
            return;
        }

        printRev(n-1);// recursive call
        // HERE first the recursive call will be executed 
        // then the print statement will be executed

        // when n=1 call will be made for n=0 it will return 
        // then print the number
        System.out.println(n);
    }
}
