class Solution {
    public long countSubarrays(int[] nums,long k) {
        long c=0;
        long sum=0;
        long s=1;
        long[] p=new long[nums.length];
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
            p[i]=sum;
        }
        int i=0;
        int j=0;
        while(i<nums.length){
            if(i==0){
                sum=p[i];
            }
            else{
                if(j==0){
                    sum=p[i]*(i-j+1);
                }
                else{
                    sum=(p[i]-p[j-1])*(i-j+1);
                }
            }
            if(sum<k){
                c=c+i-j+1;
            }
            else{
                while(sum>=k && j<=i){
                    sum=(p[i]-p[j])*(i-j);
                    j=j+1;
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