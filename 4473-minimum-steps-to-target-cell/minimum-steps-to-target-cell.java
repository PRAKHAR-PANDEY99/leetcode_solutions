class Solution {
    class Pair{
        int i;
        int j;
        int c;
        Pair(int i , int j,int c){
            this.i=i;
            this.j=j;
            this.c=c;
        }
    }
    public int minStepsToTarget(int[][] grid, int[] target) {
        int[][] vis=new int[grid.length][grid[0].length];
        Queue<Pair> q=new LinkedList<>();
        int m=grid.length;
        int n=grid[0].length;
    for(int i=0;i<n;i++){
        if((grid[0][i]&1)!=0){
        vis[0][i]=1;
        q.offer(new Pair(0,i,1));
        }
    }
    for(int i=0;i<n;i++){
    if((grid[m-1][i]&4)!=0){
        vis[m-1][i]=1;
        q.offer(new Pair(m-1,i,1));
    }
}    
    for(int i=0;i<m;i++){
    if((grid[i][0]&8)!=0){
        vis[i][0]=1;
        q.offer(new Pair(i,0,1));
    }
}   
    for(int i=0;i<m;i++){
    if((grid[i][n-1]&2)!=0){
        vis[i][n-1]=1;
        q.offer(new Pair(i,n-1,1));
    }
    }
    while(!q.isEmpty()){
    Pair p=q.poll();
    if(p.i==target[0] && p.j==target[1]){
        return p.c;
    }
    int ni=p.i-1;
    int nj=p.j;
    if(ni>=0 && (grid[p.i][p.j]&1)!=0 && vis[ni][nj]!=1){
        vis[ni][nj]=1;
        q.offer(new Pair(ni,nj,p.c+1));
    }
    ni=p.i;
    nj=p.j+1;
    if(nj<n && (grid[p.i][p.j]&2)!=0 && vis[ni][nj]!=1){
    vis[ni][nj]=1;
        q.offer(new Pair(ni,nj,p.c+1));
    }
    ni=p.i+1;
    nj=p.j;
    if(ni<m && (grid[p.i][p.j]&4)!=0 && vis[ni][nj]!=1){
        vis[ni][nj]=1;
    q.offer(new Pair(ni,nj,p.c+1));
    }
    ni=p.i;
    nj=p.j-1;
    if(nj>=0 && (grid[p.i][p.j]&8)!=0 && vis[ni][nj]!=1){
    vis[ni][nj]=1;
        q.offer(new Pair(ni,nj,p.c+1));
    }
    }
    return -1;

    }
}