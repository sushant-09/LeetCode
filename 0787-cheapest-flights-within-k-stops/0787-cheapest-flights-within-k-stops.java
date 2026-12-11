class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : flights) {
            adj.get(edge[0]).add(new int[]{edge[1], edge[2]});
        }
        int[][] dist = new int[n][k+2];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[0],b[0])
        );
        dist[src][0] = 0;
        pq.offer(new int[]{0,src,0});
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int cost = curr[0], currCity=curr[1], stops=curr[2];
            if(currCity == dst) return cost;
            if(stops>k) continue;
            for(int[] i:adj.get(currCity)){
                int nextCity=i[0], wt=i[1];
                if(dist[nextCity][stops+1] > cost+wt){
                    dist[nextCity][stops+1]=cost+wt;
                    pq.offer(new int[]{dist[nextCity][stops+1],nextCity,stops+1});
                }
            }
        }
        return -1;
    }
}