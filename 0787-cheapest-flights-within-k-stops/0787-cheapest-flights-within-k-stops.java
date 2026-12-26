class Solution {
    public class Pair{
        int node;
        int cost;
        Pair(int node,int cost){
            this.node=node;
            this.cost=cost;
        }
    }
    public class Triplet{
        int node;
        int cost;
        int stops;
        Triplet(int node,int cost,int stops){
            this.node=node;
            this.cost=cost;
            this.stops=stops;
        }
    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Queue<Triplet> pq = new LinkedList<>();
        int [] ans = new int[n];
        Arrays.fill(ans,Integer.MAX_VALUE);
        ans[src]=0;
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0; i<flights.length;i++){
            int v=flights[i][0];
            int c=flights[i][1];
            int p=flights[i][2];
            adj.get(v).add(new Pair(c,p));

        }

        pq.add(new Triplet(src,0,0));
        while(pq.size()>0){
            Triplet top=pq.remove();
        
            for(Pair p : adj.get(top.node)){
                int totalPrice = p.cost+top.cost;
                if(top.stops==k+1) continue;
                if(totalPrice<ans[p.node]){
                    ans[p.node]=totalPrice;
                    pq.add(new Triplet(p.node,totalPrice,top.stops+1));
                }
            }
        }
        if(ans[dst]==Integer.MAX_VALUE) return -1;
        return ans[dst];
        
    }
}