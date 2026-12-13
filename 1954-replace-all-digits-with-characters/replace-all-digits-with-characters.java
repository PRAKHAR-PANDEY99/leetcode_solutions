class Solution {
    public String replaceDigits(String s) {
        int i=1;
        StringBuilder sb=new StringBuilder();
        while(i<s.length()){
            char c=s.charAt(i-1);
            int n=s.charAt(i)-'0';
            sb.append(c);
            char v=(char)(c+n);
            sb.append(v);
            i=i+2;

        }
        if(s.length()%2!=0){
            sb.append(s.charAt(s.length()-1));
        }

        return sb.toString();
        
    }
}