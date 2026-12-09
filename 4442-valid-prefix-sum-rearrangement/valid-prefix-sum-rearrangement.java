
class Solution {
    public int[] rearrangeArray(int[] nums,long k) {
        long sum=0;

        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];

            if(sum==k){
                int j=i+1;

                while(j<nums.length){
                    if(nums[j]!=nums[i]){
                        int temp=nums[i];
                        nums[i]=nums[j];
                        nums[j]=temp;
                        return nums;
                    }
                    j++;
                }

                if(i!=0 && i+1<nums.length){
                    j=i-1;

                    while(j>=0){
                        if(nums[j]!=nums[i+1]){
                            int temp=nums[i+1];
                            nums[i+1]=nums[j];
                            nums[j]=temp;
                            return nums;
                        }
                        j--;
                    }
                }

                return new int[]{};
            }
        }

        return nums;
    }
}
