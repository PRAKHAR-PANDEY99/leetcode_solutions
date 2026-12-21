class Solution {
    public int nthUglyNumber(int n) {
        TreeSet<Long> set=new TreeSet<>();
        set.add(1L);
        long nn=0;
        while(n>=1){
            nn=set.pollFirst();
            set.add(nn*2);
            set.add(nn*3);
            set.add(nn*5);
            n--;
        }
        return (int)nn;
    }
}