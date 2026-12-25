import java.util.HashMap;

public class CharT{
    public static void main(String[] args){
        String s="bbacba";
        int n = s.length();

        int count=0;
        int l=0;
        int r=0;
        HashMap<Character, Integer> mpp = new HashMap<>();

        while(r<n){
            mpp.put(s.charAt(r), r);

            while(mpp.size()==3){


                count +=n-r;
                if (mpp.get(s.charAt(l)) == l) {
                    mpp.remove(s.charAt(l));
                }
  
                l++;

            }
            r++;
        }

        System.out.println(mpp);
        System.out.println(count);
    }
}