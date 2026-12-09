public class SumDigitRec {
    public static void main(String[] args){

        int ans = sumDigit(1342);
        System.out.println(ans);
    }

    // digit sum problem in recursion
    // digit = 1342
    // 1 + 3 + 4 + 2 = 10

    // rem and quotient
    // 1342 % 10 = 2
    // 1342 / 10 = 134

    static int sumDigit(int n){
        if(n==0){
            return 0;
        }
        return n%10 + sumDigit(n/10); // recursive call
    }
}

// 27:10 done till here (Kunal recursion video)
