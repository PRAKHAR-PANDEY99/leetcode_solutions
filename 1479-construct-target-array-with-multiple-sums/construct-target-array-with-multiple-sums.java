class Solution {
    public boolean isPossible(int[] target) {
        PriorityQueue<Long> pq=new PriorityQueue<>(Collections.reverseOrder());
        long sum=0;
        for(int i=0;i<target.length;i++){
            pq.offer((long)target[i]);
            sum+=target[i];
        }
        while(true){
            long k=pq.poll();
            if(k==1)return true;
            long x=sum-k;
            if(x==0 || k<=x)return false;
            long o=k%x;
            if(o==0)o=x;
            sum=sum-k+o;
            pq.offer(o);
        }
    }
}