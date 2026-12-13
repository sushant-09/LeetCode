class Solution {
    private void dfs(List<List<Integer>> adj, boolean[] visited, int node){
        if(!visited[node]){
            visited[node]=true;
            for(int next:adj.get(node)){
                dfs(adj,visited,next);
            }
        }
    }
    public int makeConnected(int n, int[][] connections) {
        int e=connections.length;
        if(e<n-1) return -1;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] conn:connections){
            int u=conn[0], v=conn[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited = new boolean[n];
        int count=0;
        for(int i=0; i<n; i++){
            if(!visited[i]){
                dfs(adj,visited,i);
                count++;
            }
        }
        return count-1;
    }
}