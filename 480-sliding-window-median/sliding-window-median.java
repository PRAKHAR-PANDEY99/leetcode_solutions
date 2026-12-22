class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> large=new PriorityQueue<>();
        PriorityQueue<Integer> small=new PriorityQueue<>(Collections.reverseOrder());
        Map<Integer,Integer> delayed=new HashMap<>();
        int smallSize=0;
        int largeSize=0;
        double[] ans=new double[nums.length-k+1];
        for(int i=0;i<k;i++){
            int num=nums[i];
            if(small.isEmpty() || num<=small.peek()){
                small.offer(num);
                smallSize++;
            }
            else{
                large.offer(num);
                largeSize++;
            }
            if(smallSize>largeSize+1){
                large.offer(small.poll());
                smallSize--;
                largeSize++;
            }
            else if(largeSize>smallSize){
                small.offer(large.poll());
                largeSize--;
                smallSize++;
            }
        }
        if(k%2==1){
            ans[0]=small.peek();
        }
        else{
            ans[0]=((double)small.peek()+large.peek())/2.0;
        }
        int i=0;
        int j=k;
        while(j<nums.length){
            int num=nums[i];
            delayed.put(num,delayed.getOrDefault(num,0)+1);
            if(num<=small.peek()){
                smallSize--;
            }
            else{
                largeSize--;
            }
            while(!small.isEmpty() && delayed.containsKey(small.peek())){
                int x=small.poll();
                delayed.put(x,delayed.get(x)-1);
                if(delayed.get(x)==0){
                    delayed.remove(x);
                }
            }
            while(!large.isEmpty() && delayed.containsKey(large.peek())){
                int x=large.poll();
                delayed.put(x,delayed.get(x)-1);
                if(delayed.get(x)==0){
                    delayed.remove(x);
                }
            }
            if(smallSize>largeSize+1){
                large.offer(small.poll());
                smallSize--;
                largeSize++;
            }
            else if(largeSize>smallSize){
                small.offer(large.poll());
                largeSize--;
                smallSize++;
            }
            num=nums[j];
            if(smallSize==0 || num<=small.peek()){
                small.offer(num);
                smallSize++;
            }
            else{
                large.offer(num);
                largeSize++;
            }
            if(smallSize>largeSize+1){
                large.offer(small.poll());
                smallSize--;
                largeSize++;
            }
            else if(largeSize>smallSize){
                small.offer(large.poll());
                largeSize--;
                smallSize++;
            }
            while(!small.isEmpty() && delayed.containsKey(small.peek())){
                int x=small.poll();
                delayed.put(x,delayed.get(x)-1);
                if(delayed.get(x)==0){
                    delayed.remove(x);
                }
            }
            while(!large.isEmpty() && delayed.containsKey(large.peek())){
                int x=large.poll();
                delayed.put(x,delayed.get(x)-1);
                if(delayed.get(x)==0){
                    delayed.remove(x);
                }
            }
            if(k%2==1){
                ans[i+1]=small.peek();
            }
            else{
                ans[i+1]=((double)small.peek()+large.peek())/2.0;
            }
            i++;
            j++;
        }
        return ans;
    }
}