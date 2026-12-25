class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n=arr.length;
        int[] leftMin=new int[n];
        int[] rightMin=new int[n];
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        int sum=0;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(map.containsKey(sum-target)){
                int len=i-map.get(sum-target);
                min=Math.min(min,len);
            }
            leftMin[i]=min;
            map.put(sum,i);
        }
        map.clear();
        map.put(0,n);
        sum=0;
        min=Integer.MAX_VALUE;
        for(int i=n-1;i>=0;i--){
            sum+=arr[i];
            if(map.containsKey(sum-target)){
                int len=map.get(sum-target)-i;
                min=Math.min(min,len);
            }
            rightMin[i]=min;
            map.put(sum,i);
        }
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<n-1;i++){
            if(leftMin[i]!=Integer.MAX_VALUE && rightMin[i+1]!=Integer.MAX_VALUE){
                ans=Math.min(ans,leftMin[i]+rightMin[i+1]);
            }
        }
        return ans==Integer.MAX_VALUE?-1:ans;
    }
}