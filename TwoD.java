public class TwoD{
    public static void main(String[] args){
        int[][] a = {
            {0, 1, 1, 0},
            {0, 0, 0, 0},
            {0, 1, 0, 0},
            {1, 1, 0, 0}
        };



        int n=a.length;
        // System.out.println(n);
        int count=0;
        for(int i=0; i<n; i++){
            count=0;
            for(int j=0; j<n; j++){
                   if(i == j){
            count++;
            continue;
        }
                if(a[i][j] !=0 || a[j][i] !=1){
                    break;
                }
                else{
                    count++;
                }
            }

            if(count==n){
               System.out.println(i);
            }
        }
      }
    }