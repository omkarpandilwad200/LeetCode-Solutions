class Solution {
    public class Pair implements Comparable<Pair>{
        int row;
        int col;
        int dis;
        Pair(int row,int col,int dis){
            this.row=row;
            this.col=col;
            this.dis=dis;
        }
        public int compareTo(Pair p){
            if(this.dis== p.dis) return this.row- p.row;
             return this.dis-p.dis;
        }
    }
    public int minimumEffortPath(int[][] h) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        int[][] ans = new int [h.length][h[0].length];
      for(int i=0;i<h.length;i++){
        for(int j=0;j<h[0].length;j++){
            ans[i][j]=Integer.MAX_VALUE;
        }
      } 
        int r[] = {-1,0,1,0};
        int c[] = {0,-1,0,1};
        ans[0][0]=0;
        pq.add(new Pair(0,0,0));
        while(pq.size()>0){
            Pair n = pq.remove();
            int row = n.row;
            int col = n.col;
            int dis = n.dis;
            if(row==h.length-1 && col==h[0].length-1) break;
            for(int i=0;i<=3;i++){
                int newRow = row+r[i];
                int newCol = col+c[i];
                if(newRow<0 ||  newCol<0 ||newRow>h.length-1  || newCol>h[0].length-1) continue;
                    int e =Math.abs(h[row][col]-h[newRow][newCol]);
                    e =Math.max(dis,e);
                    if(e<ans[newRow][newCol]){
                        ans[newRow][newCol]=e;
                        pq.add(new Pair(newRow,newCol,e));
                    }
                
            }
            
            // //top
            // if(row>0){
            //    int d = Math.abs(h[row][col]-h[row-1][col]);
            //    int e = Math.max(dis,d);
            //    if(e<ans[row-1][col]){
            //     ans[row-1][col]=e;
            //     pq.add(new Pair(row-1,col,e));
            //    }
            // }
            // //bottom
            // if((row+1)<h.length){
            //     int d=Math.abs(h[row+1][col]-h[row][col]);
            //     int e=Math.max(d,dis);
            //     if(e<ans[row+1][col]){
            //         ans[row+1][col]=e;
            //         pq.add(new Pair(row+1,col,e));
            //     }

            //     }
            //     //left
            //     if((col-1)>=0){
            //         int d = Math.abs(h[row][col]-h[row][col-1]);
            //         int e = Math.max(d,dis);
            //         if(e < ans[row][col-1]){
            //             ans[row][col-1]=e;
            //             pq.add(new Pair(row,col-1,e));
            //         }
            //     }
            //     //right
            //     if(col+1<h[0].length){
            //         int d = Math.abs(h[row][col+1]-h[row][col]);
            //         int e = Math.max(d,dis);
            //         if(e<ans[row][col+1]){
            //             ans[row][col+1]=e;
            //             pq.add(new Pair(row,col+1,e));
            //         }
            //     }
             }
            return ans[h.length-1][h[0].length-1];
        }
        
   
        
    }
