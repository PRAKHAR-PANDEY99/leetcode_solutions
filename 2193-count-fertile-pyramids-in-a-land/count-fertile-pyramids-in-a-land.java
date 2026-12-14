class Solution {
    int depth(int[][] grid,int i,int j,int[][] vis){
        if(i>=grid.length || j>=grid[0].length || i<0 || j<0){
            return 0;
        }
        if(grid[i][j]==0) return 0;
        if(vis[i][j]!=-1){
            return vis[i][j];
        }
        int c=0;
        c=Math.min(depth(grid,i+1,j-1,vis),depth(grid,i+1,j,vis));
        return vis[i][j]=1+Math.min(c,depth(grid,i+1,j+1,vis));

    }
    int depth2(int[][] grid,int i,int j,int[][] vis){
    if(i<0 || j<0 || j>=grid[0].length){
        return 0;
    }
    if(grid[i][j]==0) return 0;

    if(vis[i][j]!=-1){
        return vis[i][j];
    }
    int c=0;
    c=Math.min(depth2(grid,i-1,j-1,vis),depth2(grid,i-1,j,vis));
    return vis[i][j]=1+Math.min(c,depth2(grid,i-1,j+1,vis));
}
    public int countPyramids(int[][] grid) {
        //My Name Is Prakhar Pandey .
        int c=0;
        int[][] vis=new int[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            Arrays.fill(vis[i],-1);
        }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==1){
                    int d=depth(grid,i,j,vis);
                    c=c+d-1;
                }

            }
        }
        for(int i=0;i<grid.length;i++){
            Arrays.fill(vis[i],-1);
        }
        for(int i=0;i<grid.length;i++){
          for(int j=0;j<grid[0].length;j++){
            if(grid[i][j]==1){
            c+=depth2(grid,i,j,vis)-1;
            }
        }
        }
        return c;
    }
}