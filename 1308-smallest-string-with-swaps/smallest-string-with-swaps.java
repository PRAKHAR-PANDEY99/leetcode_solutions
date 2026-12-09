
class Solution {
    HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
    boolean[] vis;
    public void dfs(int node,ArrayList<Integer> list,
                    ArrayList<ArrayList<Integer>> adj) {
        vis[node]=true;
        list.add(node);
        for(int nei:adj.get(node)) {
            if(!vis[nei]) {
                dfs(nei,list,adj);
            }
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++) {
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<pairs.size();i++) {
            int u=pairs.get(i).get(0);
            int v=pairs.get(i).get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        vis=new boolean[n];
        int id=0;
        for(int i=0;i<n;i++) {
            if(!vis[i]) {
                ArrayList<Integer> list=new ArrayList<>();
                dfs(i,list,adj);
                map.put(id++,list);
            }
        }
        StringBuilder sb=new StringBuilder(s);
        for(ArrayList<Integer> indices:map.values()) {
            Collections.sort(indices);
            char[] chars=new char[indices.size()];
            for(int i=0;i<indices.size();i++) {
                chars[i]=s.charAt(indices.get(i));
            }
            Arrays.sort(chars);
            for(int i=0;i<indices.size();i++) {
                sb.setCharAt(indices.get(i),chars[i]);
            }
        }
        return sb.toString();
    }
}
