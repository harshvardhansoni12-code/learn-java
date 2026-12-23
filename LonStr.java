import java.util.HashMap;

/**
 * LonStr
 */
public class LonStr {
    public static void main(String[] args) {
        String s = "aaabbccd";
        int maxLen=0; 

        int n = s.length();
        HashMap<Character, Integer> mpp = new HashMap<>();
        
        int l=0;
        for(int r=0; r<n; r++){

            mpp.put(s.charAt(r), mpp.getOrDefault(s.charAt(r), 0) + 1);

            while(mpp.size()>2){

                if(mpp.containsKey(s.charAt(l))){
                    if(mpp.get(s.charAt(l))>0){
                        mpp.put(s.charAt(l), mpp.get(s.charAt(l)) - 1);
                    }
                    if(mpp.get(s.charAt(l)) == 0) {
                    mpp.remove(s.charAt(l));
                }
                }
                l++;
            }

            
            if(mpp.size()<=2){
                maxLen= Math.max(maxLen, r-l+1);
            }
            
        }


    
        System.out.println(maxLen);
    }
   

}
















        // HashMap<Character, Integer> mpp= new HashMap<>();
        // for(int i=0; i<s.length(); i++) {
        //     mpp.clear();
        //     for(int j=i; j<s.length(); j++){
        //         mpp.put(s.charAt(j), j);
        //         if(mpp.size()<=2){
        //             maxLen = Math.max(maxLen , j-i+1);
        //         }else{
        //             break;
        //         }
        //     }

    