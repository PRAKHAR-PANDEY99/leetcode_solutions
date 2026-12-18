
class Solution {
    long fn(int i,int[] nums,int[] cost,int k,long[] pre,long[] pref,long[] dp){
        if(i>=nums.length) return 0;

        if(dp[i]!=-1) return dp[i];
        long c=(i>0) ? pref[i-1] : 0;
        long rem=pref[nums.length-1]-c;
        long min=Long.MAX_VALUE;
        for(int j=i;j<nums.length;j++){
            long cc=pref[j]-c;
            long m=pre[j]*cc+(long)k*rem+fn(j+1,nums,cost,k,pre,pref,dp);
            min=Math.min(min,m);
        }
        return dp[i]=min;
    }
    public long minimumCost(int[] nums,int[] cost,int k) {
        int n=nums.length;
        long[] pre=new long[n];
        long[] pref=new long[n];
        long sum=0;
        long csum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            csum+=cost[i];
            pre[i]=sum;
            pref[i]=csum;
        }
        long[] dp=new long[n+1];
        Arrays.fill(dp,-1);
        return fn(0,nums,cost,k,pre,pref,dp);
    }
}
