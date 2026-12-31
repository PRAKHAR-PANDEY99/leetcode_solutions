class Solution {
    class Pair{
        int i;
        int j;
        double f;
        Pair(int i,int j,double f){
            this.i=i;
            this.j=j;
            this.f=f;
        }
    }
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        PriorityQueue<Pair> q=new PriorityQueue<>((a,b)->Double.compare(a.f,b.f));
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                q.offer(new Pair(i,j,(double)arr[i]/arr[j]));
            }
        }
        int[] ans=new int[2];
        while(k!=0){
            Pair p=q.poll();
            ans=new int[]{arr[p.i],arr[p.j]};
            k--;
        }
        return ans;
        
    }
}