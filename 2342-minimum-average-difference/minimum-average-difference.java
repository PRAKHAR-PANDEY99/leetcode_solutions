class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] p=new long[nums.length];
        long[] ss=new long[nums.length];
        long s=0;
        for(int i=0;i<nums.length;i++){
            s=s+nums[i];
            p[i]=s;
        }
        s=0;
        for(int i=nums.length-1;i>=0;i--){
            s=s+nums[i];
            ss[i]=s;

        }
        long min=Integer.MAX_VALUE;
        int n=nums.length;
        int j=0;
        for(int i=0;i<n;i++){
            long d=p[i]/(i+1);
            long dd=0;

            if(i+1<n){
                dd=ss[i+1]/(n-i-1);
            }
            long an=Math.abs(d-dd);
            if(min>an){
                min=an;
                j=i;
            }
        }
        return j;
        
    }
}