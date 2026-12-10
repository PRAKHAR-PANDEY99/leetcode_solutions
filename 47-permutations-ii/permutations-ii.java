
class Solution {
    static void permu(List<List<Integer>> list,int[] nums,List<Integer> per,boolean[] freq){
        if(per.size()==nums.length){
            list.add(new ArrayList<>(per));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(freq[i]) continue;
            if(i>0 && nums[i]==nums[i-1] && !freq[i-1]) continue;
            freq[i]=true;
            per.add(nums[i]);
            permu(list,nums,per,freq);
            per.remove(per.size()-1);
            freq[i]=false;
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        boolean[] freq=new boolean[nums.length];
        List<List<Integer>> list=new ArrayList<>();
        Arrays.sort(nums);
        permu(list,nums,new ArrayList<>(),freq);
        return list;
    }
}
