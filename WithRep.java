import java.util.HashMap;

public class WithRep {
    public static void main(String[] args){
        HashMap<Character, Integer> mpp = new HashMap<>();

        String s ="cadbzabcd";

        int n=s.length();

        int i=0;
        int j=0;

        int size=0;
        while(j<n){

            while(!mpp.isEmpty() && mpp.containsKey(s.charAt(j))){
                 size = Math.max(size, j - i);
                i++;
                j = i;
                i=j;
                mpp.clear();
                continue;
            }
            mpp.put(s.charAt(j), j);
            j++;


        }
        System.out.println(size);
    }
}
