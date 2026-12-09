class Solution {
    public String decryptMessage(String s) {
        List<Long> list=new ArrayList<>();
        int i=0;
        while(i<s.length()){
            if(s.charAt(i)=='#'){
                StringBuilder sb=new StringBuilder();
                i=i+1;
                while( i<s.length() && Character.isDigit(s.charAt(i))){
                sb.append(s.charAt(i));
                i++;
                }
                list.add(Long.parseLong(sb.toString()));
            }
            i++;

        }
        StringBuilder ss=new StringBuilder();
        i=0;
        int j=0;
        while(i<s.length()){
            if(s.charAt(i)==' ' || i==0){
                if(i!=0){
                    i=i+1;
                }
                long k=list.get(j)%26;
                StringBuilder sb=new StringBuilder();
                while(s.charAt(i)!='#'){
                    sb.append((char)('a'+(s.charAt(i)-'a'-k+26)%26));
                    i++;
                }
                j=j+1;
                ss.append(sb);
                if(j<list.size()){
                    ss.append(' ');
                }
                
                
            }
            i++;
        }
        return ss.toString();
    }
}