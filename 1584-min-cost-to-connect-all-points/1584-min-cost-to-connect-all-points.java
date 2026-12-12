class Solution {
    public int minCostConnectPoints(int[][] points) {
        int m=points.length;
        int[][]adj = new int[m][m];
        for(int i=0; i<m; i++){
            for(int j=i+1; j<m; j++){
                int[] start = points[i], end = points[j];
                adj[i][j]=Math.abs(start[0]-end[0]) + Math.abs(start[1]-end[1]);
                adj[j][i]=adj[i][j];
            }
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        boolean[] visited = new boolean[m];
        int cost = 0;
        pq.offer(new int[]{0,0});
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int wt = curr[0], point=curr[1];
            if(visited[point]) continue;
            visited[point]=true;
            cost += wt;
            for(int i=0; i<m; i++){
                if(visited[i]) continue;
                pq.offer(new int[]{adj[point][i],i});
            }
        }
        return cost;
    }
}