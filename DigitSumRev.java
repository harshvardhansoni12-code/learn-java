class DigitSumRev {
    public static void main(String[] args) {
    //

    System.out.println(10/10);
    int d = Sum(1234);

    System.out.println(d);


    }
    static int Sum(int digit){
        if (digit == 0) {
            return 0;
        }
        return digit % 10 + Sum(digit / 10);
    }
}
