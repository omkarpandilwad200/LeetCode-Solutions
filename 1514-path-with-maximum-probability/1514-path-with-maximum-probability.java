class Solution {
    public class Pair{
        int node;
        double prob;
        Pair(int node,double prob){
            this.node=node;
            this.prob=prob;
        }
    }
    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            int a=edges[i][0];
            int b=edges[i][1];
            double pro=succProb[i];
            adj.get(a).add(new Pair(b,pro));
            adj.get(b).add(new Pair(a,pro));
        }

        double[] ans=new double[n];
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Double.compare(b.prob, a.prob));
      
        pq.add(new Pair(start,1.0));

        while(pq.size()>0){
          
            Pair top = pq.remove();
            if (top.node == end) return top.prob;
            if(top.prob<ans[top.node]) continue;
            for(Pair p : adj.get(top.node)){
                double totalP=p.prob*top.prob;
                if(totalP > ans[p.node]){
                    ans[p.node]=totalP;
                    pq.add(new Pair(p.node,totalP));
                }
            }
        }
        return ans[end];
    }
}