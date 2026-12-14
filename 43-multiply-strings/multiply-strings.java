class Solution {
    String mul(String s,char c,HashMap<String,String> map){
    int i=s.length()-1;

    if(map.containsKey(s+Character.toString(c))){
        return map.get(s+Character.toString(c));
    }
    int carry=0;
    int cc=c-'0';
    StringBuilder sum=new StringBuilder();
    while(i>=0){
        int m=s.charAt(i)-'0';
        int mm=m*cc+carry;
        int last=mm%10;
        carry=mm/10;
        sum.append(last);
        i--;
    }
    if(carry>0){
        sum.append(carry);
    }
    String g=sum.reverse().toString();
    map.put(s+Character.toString(c),g);
    return g;
}
String add(String s1,String s2){
    int i=s1.length()-1;
    int j=s2.length()-1;
    int carry=0;
    StringBuilder sum=new StringBuilder();
    while(i>=0 || j>=0 || carry>0){
        int a=0,b=0;
        if(i>=0){
            a=s1.charAt(i)-'0';
            i--;
        }
        if(j>=0){
            b=s2.charAt(j)-'0';
            j--;
        }
        int val=a+b+carry;
        sum.append(val%10);
        carry=val/10;
    }

    return sum.reverse().toString();
}
    public String multiply(String num1, String num2) {
        int i=num1.length()-1;
        int j=num2.length()-1;
        int k=0;
        HashMap<String,String> map=new HashMap<>();
        String addd="";
            if(num2.equals("0")  || num1.equals("0")){
            return "0";
        }
        while(j>=0){
            String r=mul(num1,num2.charAt(j),map);
            StringBuffer rr=new StringBuffer(r);
            rr.append("0".repeat(k));
            k++;
            addd=add(rr.toString(),addd);
            j--;
        } 
        return addd;
    }
}