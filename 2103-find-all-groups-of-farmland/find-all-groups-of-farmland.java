class Solution {
    class Pair{
        int endi;
        int endj;
        Pair(int endi,int endj){
            this.endi=endi;
            this.endj=endj;
        }
    }
    public int[][] findFarmland(int[][] land) {
        int[][] vis=new int[land.length][land[0].length];
        Queue<Pair> q=new LinkedList<>();
        ArrayList<int[]> ans=new ArrayList<>();
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[i].length;j++){
                if(vis[i][j]==0 && land[i][j]==1){
                    q.offer(new Pair(i,j));
                    vis[i][j]=1;
                    int maxRow=i;
                    int maxCol=j;
                    while(!q.isEmpty()){
                        Pair p=q.poll();
                        maxRow=Math.max(maxRow,p.endi);
                        maxCol=Math.max(maxCol,p.endj);
                        if(p.endj+1<land[0].length && land[p.endi][p.endj+1]==1 && vis[p.endi][p.endj+1]==0){
                            vis[p.endi][p.endj+1]=1;
                            q.offer(new Pair(p.endi,p.endj+1));
                        }
                        if(p.endi+1<land.length && land[p.endi+1][p.endj]==1 && vis[p.endi+1][p.endj]==0){
                            vis[p.endi+1][p.endj]=1;
                            q.offer(new Pair(p.endi+1,p.endj));
                        }
                    }
                    ans.add(new int[]{i,j,maxRow,maxCol});
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}