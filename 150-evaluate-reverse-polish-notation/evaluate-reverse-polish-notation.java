class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> q=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String s=tokens[i];
            if(s.equals("*")){
                int b=q.pop();
                int a=q.pop();
                q.push(a*b);
            }
            else if(s.equals("-")){
                int b=q.pop();
                int a=q.pop();
                q.push(a-b);
            }
            else if(s.equals("+")){
                int b=q.pop();
                int a=q.pop();
                q.push(a+b);
            }
            else if(s.equals("/")){
                int b=q.pop();
                int a=q.pop();
                q.push(a/b);
            }
            else{
                q.push(Integer.parseInt(s));
            }
        }

        return q.pop();
    }
}