
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,HashSet<Character>> map=new HashMap<>();
        int n=sub.length();
        int m=s.length();
        for(int k=0;k<mappings.length;k++){
            map.putIfAbsent(mappings[k][0],new HashSet<>());
            map.get(mappings[k][0]).add(mappings[k][1]);
        }
        int i=0;
        int j=0;
        int start=0;

        while(start<m && j<n && i<m){
            if(s.charAt(i)==sub.charAt(j)){
                if(j==0) start=i;
                i++;
                j++;
            }
            else if(map.containsKey(sub.charAt(j)) &&
                    map.get(sub.charAt(j)).contains(s.charAt(i))){
                i++;
                j++;
            }
            else{
                start++;
                i=start;
                j=0;
            }

            if(j==n) return true;
        }

        return false;
    }
}
