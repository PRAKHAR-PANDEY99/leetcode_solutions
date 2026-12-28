class Solution {
    public boolean closeStrings(String word1, String word2) {
        if(word1.length()> word2.length() || word1.length()<word2.length()){
            return false;
        }
        HashSet<Character> set1=new HashSet<>();
        HashSet<Character> set2=new HashSet<>();
        int[] freq1=new int[26];
        int[] freq2=new int[26];
        for(int i=0;i<word1.length();i++){
            freq1[word1.charAt(i)-'a']++;
            set1.add(word1.charAt(i));  
        }
        for(int i=0;i<word2.length();i++){
            freq2[word2.charAt(i)-'a']++;
            set2.add(word2.charAt(i));  
        }
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<26;i++){
            if(freq1[i]>0){
                map.put(freq1[i],map.getOrDefault(freq1[i],0)+1);
                if(!set2.contains((char)('a'+i))){
                    return false;
                }
            }
            if(freq2[i]>0){
                if(!set1.contains((char)('a'+i))){
                    return false;
                }
            }
        }
        for(int i=0;i<26;i++){
            if(freq2[i]>0){
                if(map.containsKey(freq2[i])){
                    map.put(freq2[i],map.get(freq2[i])-1);
                    if(map.get(freq2[i])==0){
                        map.remove(freq2[i]);
                    }
                }
                else{
                    return false;
                }
            }
        }
        return true;

    }
}