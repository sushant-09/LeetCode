class Solution {
    public int minimumCost(int n, int[][] connections) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] connection:connections){
            int u=connection[0], v=connection[1], w=connection[2];
            adj.get(u).add(new int[]{v,w});
            adj.get(v).add(new int[]{u,w});
        }
        int cost=0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        pq.offer(new int[]{0,1});
        boolean[] visited = new boolean[n+1];
        while(!pq.isEmpty()){
            int[] curr= pq.poll();
            int wt = curr[0], city = curr[1];
            if(visited[city]) continue;
            visited[city]=true;
            cost += wt;
            for(int[] neighbours:adj.get(city)){
                if(visited[neighbours[0]]) continue;
                pq.offer(new int[]{neighbours[1],neighbours[0]});
            }
        }
        for(int i=1; i<=n; i++){
            if(visited[i]==false) return -1;
        }
        return cost;
    }
}