class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge:times){
            adj.get(edge[0]).add(new int[]{edge[1],edge[2]});
        }
        int[] dist = new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[k]=0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        pq.offer(new int[]{0,k});
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int node = curr[1], cost = curr[0];
            for(int[] i:adj.get(node)){
                int next = i[0], weight = i[1];
                if(dist[next] > dist[node]+weight){
                    dist[next] = dist[node]+weight;
                    pq.offer(new int[]{dist[next],next});
                }
            }
        }
        int res=0;
        for(int i=1; i<=n; i++){
            if(dist[i]==Integer.MAX_VALUE){
                return -1;
            }
            res = Math.max(res,dist[i]);
        }
        return res;
    }
}