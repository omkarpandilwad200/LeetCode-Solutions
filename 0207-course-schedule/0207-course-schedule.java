class Solution {

    private boolean dfs (int i, boolean[] visited,boolean[] path,ArrayList<ArrayList<Integer>> adj){
        visited[i]=true;
        path[i]=true;
        for(int ele: adj.get(i)){
            if(!visited[ele]){
                if(dfs(ele,visited,path,adj)){
                    return true;
                }
            }
            else if(path[ele]){
                return true;
            }
        }
        path[i]=false;
        return false;
    }
    public boolean canFinish(int n, int[][] pre) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        boolean [] visited = new boolean[n];
        boolean [] path = new boolean[n];
        // int[] indegree=new int[n];
        for(int i=1;i<=n;i++){
            adj.add(new ArrayList<>());
        }
         for(int i=0;i<pre.length;i++){
             int a=pre[i][0], b=pre[i][1];
            adj.get(b).add(a);
        //     indegree[a]++;
         }
        for(int j=0;j<n;j++){
            if(!visited[j]){
                if(dfs(j,visited,path,adj)){
                    return false;
                }
            }

        }
        return true;

    //     //kahns Algorithm       
    //     Queue<Integer> q = new LinkedList<>();
    //     ArrayList<Integer> ans = new ArrayList<>();

    //     for(int i=0;i<n;i++){
    //         if(indegree[i]==0){
    //             q.add(i);
    //         }
    //     }

    //     while(!q.isEmpty()){
    //         int front = q.remove();
    //         ans.add(front);
        
    //         for(int ele : adj.get(front)){
    //             indegree[ele]--;
    //             if(indegree[ele]==0){
    //                 q.add(ele);
    //             }


    //         }
    //     }
        
    //     return (ans.size()==n);
        
     }
}