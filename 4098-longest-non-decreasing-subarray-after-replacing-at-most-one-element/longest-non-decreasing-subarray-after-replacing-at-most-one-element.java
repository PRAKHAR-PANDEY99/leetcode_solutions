class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int i=0;
        int j=1;
        int result=1;
        int prev=0;
        while(i<n){
            j=i;
            while(j<n && j+1<n && nums[j]<=nums[j+1]){
                j++;
            }
            int len=j-i+1;
            result=Math.max(result,Math.min(len+1,n));
            if(i>=2){
                boolean changeLeft=nums[i-2]<=nums[i];
                boolean right= i+1<n && nums[i-1]<=nums[i+1];
                if(changeLeft || right){
                    result=Math.max(result,prev+len);
                }
            }
            prev=len;
            i=j+1;

        }
        return result;
        
    }
}