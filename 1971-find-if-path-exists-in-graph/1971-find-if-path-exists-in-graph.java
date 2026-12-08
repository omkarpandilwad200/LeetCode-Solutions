class Solution {
    public boolean validPath(int n, int[][] edges, int start, int end) {
        if(start==end) return true;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n;i++){
            List<Integer> list = new ArrayList<>();
            adj.add(list);
        }
        for(int i=0;i<edges.length;i++){
            int a = edges[i][0], b = edges[i][1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        boolean[] vis = new boolean[n]; // false
        vis[start] = true;
        //bfs(start,adj,vis,end);
        dfs(start,adj,vis,end);
        return vis[end];
        
    }
    private void dfs(int curr, List<List<Integer>> adj, boolean[] vis, int end) {
    vis[curr] = true; // Mark visited first!
    if (curr == end) return;
    
    for (int neighbor : adj.get(curr)) {
        if (!vis[neighbor]) {
            dfs(neighbor, adj, vis, end);
        }
    }
}
    // bfs ......................................................................
    private void bfs(int start, List<List<Integer>> adj, boolean [] vis, int end ){
        Queue<Integer> q=new LinkedList<>();
        q.add(start);
        while(q.size()>0){
            int front = q.remove();
            for(int ele : adj.get(front)){
                if(!vis[ele]){
                    q.add(ele);
                    vis[ele]=true;
                    if(ele==end) return;
                }
            }
        }
    }
}