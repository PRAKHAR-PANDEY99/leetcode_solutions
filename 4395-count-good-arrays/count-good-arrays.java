class Solution {
    int mod=1000000007;
    int[][] dp;
    public int countGoodArrays(int[] nums) {
        int n=nums.length;
        dp=new int[n][101];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return fn(0,0,nums);
    }
    int fn(int i,int prev,int[] nums){
        if(i==nums.length){
            return 1;
        }
        if(dp[i][prev]!=-1){
            return dp[i][prev];
        }
        long count=0;
        if(i==0){
            for(int x=1;x<=nums[i];x++){
                count=(count+fn(i+1,x,nums))%mod;
            }
        }else{
            if(prev-1>=1 && prev-1<=nums[i]){
                count+=fn(i+1,prev-1,nums);
            }
            if(prev<=nums[i]){
                count+=fn(i+1,prev,nums);
            }
            if(prev+1<=nums[i]){
                count+=fn(i+1,prev+1,nums);
            }
        }
        return dp[i][prev]=(int)(count%mod);
    }
}