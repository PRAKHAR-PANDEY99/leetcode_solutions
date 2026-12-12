class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int i=0;
        int j=nums.length-1;
        long p=1;
        long a=Math.abs(nums[i]);
        long b=Math.abs(nums[j]);
        int g=0;
        if(a>b){
            p=p*a;
            i++;
        }
        else if(a==b){
            p=p*a*a;
            g=1;
        }
        else{
            p=p*b;
            j--;
        }
        if(g!=1){
            a=Math.abs(nums[i]);
            b=Math.abs(nums[j]);
            if(a>b){
                p=p*a;
            }
            else{
                p=p*b;
            }
        }
        p=p*100000;
        return p;
    }
}