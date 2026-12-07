
import java.util.*;

class Solution {
    public int minimumBuckets(String hamsters) {
        int c=0;
        int n=hamsters.length();
        HashSet<Integer> set=new HashSet<>();
        for(int i=1;i<n-1;i++){
            if(hamsters.charAt(i)=='.' &&
               hamsters.charAt(i-1)=='H' &&
               hamsters.charAt(i+1)=='H' &&
               !set.contains(i-1) &&
               !set.contains(i+1)){
                c++;
                set.add(i-1);
                set.add(i+1);
            }
        }
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i)=='H' && !set.contains(i)){

                if(i+1<n && hamsters.charAt(i+1)=='.'){
                    set.add(i);
                    set.add(i+1);
                    c++;
                }
                else if(i>0 && hamsters.charAt(i-1)=='.'){
                    set.add(i);
                    set.add(i-1);
                    c++;
                }
                else{
                    return -1;
                }
            }
        }

        return c;
    }
}
