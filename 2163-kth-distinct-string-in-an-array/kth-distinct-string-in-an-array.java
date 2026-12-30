class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashSet<String> set=new HashSet<>();
        HashSet<String> setD=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            String ss=arr[i];
            if(set.isEmpty()){
                set.add(ss);
            }
            else{
                if(set.contains(ss)){
                    setD.add(ss);
                }
                else{
                    set.add(ss);
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            if(!setD.contains(arr[i])){
                k--;
            }
            if(k==0) return arr[i];
        }
        return "";
    }
}