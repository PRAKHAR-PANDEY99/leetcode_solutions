class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int p=1;
        int c=0;
        int i=0;
        int j=0;
        while(i<nums.length){
            p=p*nums[i];
            if(p<k){
                c=c+i-j+1;
            }
            else{
                while(p>=k && j<=i){
                    p=p/nums[j];
                    j++;
                }
                if(j<=i){
                    c=c+i-j+1;
                }
            }
            i++;
        }
        return c;
        
    }
}