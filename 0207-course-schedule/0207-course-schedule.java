class Solution {
    public boolean canFinish(int n, int[][] pre) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int[] indegree=new int[n];
        for(int i=1;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<pre.length;i++){
            int a=pre[i][0], b=pre[i][1];
            adj.get(b).add(a);
            indegree[a]++;
        } 

        //kahns Algorithm       
        Queue<Integer> q = new LinkedList<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int front = q.remove();
            ans.add(front);

            for(int ele : adj.get(front)){
                indegree[ele]--;
                if(indegree[ele]==0){
                    q.add(ele);
                }


            }
        }
        
        return (ans.size()==n);
        
    }
}