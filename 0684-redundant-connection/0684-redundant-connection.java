class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        List<List<Integer>> adj = new ArrayList<>();
        
        // Use n + 1 so node numbers 1..n match list indices directly
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            
            // Check if u and v are already connected before adding this edge
            boolean[] visited = new boolean[n + 1];
            if (isConnected(u, v, visited, adj)) {
                return edge; // This edge creates the cycle
            }
            
            // Otherwise, safely add the bi-directional edge
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        
        return new int[0];
    }

    private boolean isConnected(int start, int target, boolean[] visited, List<List<Integer>> adj) {
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        visited[start] = true;

        while (!q.isEmpty()) {
            int curr = q.remove();
            if (curr == target) return true;

            for (int neighbor : adj.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.add(neighbor);
                }
            }
        }
        return false;
    }
}
