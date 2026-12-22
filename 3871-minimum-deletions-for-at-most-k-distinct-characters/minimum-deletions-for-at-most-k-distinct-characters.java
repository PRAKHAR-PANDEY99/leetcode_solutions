class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        int distinct=0;
        int ans=0;

        for(char ch:s.toCharArray()){
            if(freq[ch-'a']==0)
                distinct++;
            freq[ch-'a']++;
        }

        Arrays.sort(freq);

        for(int i=0;i<26 && distinct>k;i++){
            if(freq[i]==0)
                continue;

            ans+=freq[i];
            distinct--;
        }

        return ans;
    }
}