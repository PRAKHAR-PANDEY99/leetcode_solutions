class Solution {
    class Pair{
        int i;
        int c;
        Pair(int i,int c){
            this.i=i;
            this.c=c;
        }
    }
    public int[] dailyTemperatures(int[] temperatures) {
        int[] ans=new int[temperatures.length];
        Stack<Pair> st=new Stack<>();
        for(int i=temperatures.length-1;i>=0;i--){
            int c=temperatures[i];
            if(st.isEmpty()){
                st.push(new Pair(c,1));
                ans[i]=0;
            }
            else if(st.peek().i>c){
                ans[i]=1;
                st.push(new Pair(c,1));
            }
            else{
                int n=1;
                while(!st.isEmpty() && st.peek().i<=c){
                    Pair p=st.pop();
                    n=n+p.c;
                }
                if(!st.isEmpty()){
                    ans[i]=n;

                }
                st.push(new Pair(c,n));
            }
        }
        return ans;
        
    }
}