class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n=graph.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
         int[] indegree=new int[n];
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            for(int ele:graph[i]){
                //in original graph the edge from i to ele
                // in reversed graph the edge ele to i
                adj.get(ele).add(i);
                indegree[i]++;
            }
        }
        //kahns algorithm
        Queue<Integer> q =new LinkedList<>();
       ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(q.size()>0){
            int front=q.remove();
            ans.add(front);
            for(int ele: adj.get(front)){
                indegree[ele]--;
                if(indegree[ele]==0){
                    q.add(ele);
                }
            }
        }
        Collections.sort(ans);
       return ans; 
    }
}