class Solution {
    public int minLights(int[] lights) {
        int[] vis=new int[lights.length];
        int n=lights.length;
        if(lights.length==1 && lights[0]==1) return 0;
        for(int i=0;i<lights.length;i++){
            int v=lights[i];
            if(lights[i]>0){
                int min=Math.max(0,i-v);
                int max=Math.min(n-1,i+v);
                vis[min]=max;
            }
        }
        int c=0;
        int m=-1;
        for(int i=0;i<vis.length-1;i++){
            if(vis[i]==0 && vis[i+1]==0 && i>m){
                c=c+1;
                vis[i+1]=-1;
                if(i+2<vis.length && vis[i+2]==0){
                    vis[i+2]=-1;
                }
            }
            else if(vis[i]==0 && vis[i+1]!=0 && vis[i+1]!=-1 && i>m){
                c=c+1;
            }
            else if(vis[i]!=-1 && vis[i]>0){
                m=Math.max(vis[i],m);
            }
        }
        if(m<n-1 && vis[n-1]==0){
            c=c+1;
        } 
        return c;
    }
}