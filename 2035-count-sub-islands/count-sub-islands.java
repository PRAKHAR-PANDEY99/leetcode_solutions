class Solution {
    class Pair{
        int i;
        int j;
        Pair(int i,int j){
            this.i=i;
            this.j=j;
        }
    }
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int[][] vis=new int[grid2.length][grid2[0].length];
        int[] rr={0,0,1,-1};
        int[] cc={-1,1,0,0};
        int c=0;
        Queue<Pair> q=new LinkedList<>();
        for(int i=0;i<grid2.length;i++){
            for(int j=0;j<grid2[0].length;j++){
                if(vis[i][j]!=1 && grid2[i][j]==1){
                    q.offer(new Pair(i,j));
                    vis[i][j]=1;
                    boolean g=true;
                    while(!q.isEmpty()){
                        Pair p=q.poll();
                        if(grid1[p.i][p.j]!=1){
                            g=false;
                        }
                        for(int k=0;k<4;k++){
                            if(p.i+rr[k]>=0 && p.i+rr[k]<grid1.length && p.j+cc[k]>=0 && p.j+cc[k]<grid1[0].length && grid2[p.i+rr[k]][p.j+cc[k]]==1 && vis[p.i+rr[k]][p.j+cc[k]]!=1){
                                q.offer(new Pair(p.i+rr[k],p.j+cc[k]));
                                vis[p.i+rr[k]][p.j+cc[k]]=1;
                            }
                        }
                    }
                    if(g==true){
                        c=c+1;
                    }
                }
            }
        }
        return c;

        
    }
}