
class Solution {
    HashMap<Integer,Integer> parent=new HashMap<>();
    HashMap<Integer,Integer> size=new HashMap<>();
    public int find(int x){
        if(parent.get(x)!=x){
            parent.put(x,find(parent.get(x)));
        }
        return parent.get(x);
    }
    public void union(int x,int y){
        int a=find(x);
        int b=find(y);
        if(a==b){
            return;
        }
        if(size.get(a)<size.get(b)){
            int temp=a;
            a=b;
            b=temp;
        }
        parent.put(b,a);
        size.put(a,size.get(a)+size.get(b));
    }
    public int minOperations(int[] nums) {
        for(int x:nums){
            parent.put(x,x);
            size.put(x,1);
        }
        int c=0;
        int i=0;
        int j=nums.length-1;
        while(i<j){
            if(find(nums[i])!=find(nums[j])){
                union(nums[i],nums[j]);
                c++;
            }

            i++;
            j--;
        }

        return c;
    }
}
