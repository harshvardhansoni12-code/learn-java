public class Rec{
    public static void main(String[] args){
        PrintN(5); // function call
    }

    static void PrintN(int n){ // int passed in the method

        if(n==0){ // base condition
            return;
        }

        System.out.println("harsh");
       

        PrintN(n-1);
    }
}