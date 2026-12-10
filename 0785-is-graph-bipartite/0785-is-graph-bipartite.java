class Solution {
    public boolean isBipartite(int[][] graph) {
        Queue<Integer> q = new ArrayDeque<>();
        int n=graph.length;
        int[] colour = new int[n];
        Arrays.fill(colour,-1);
        for(int i=0; i<n; i++){
            if(colour[i]!=-1) continue;
            colour[i]=1;
            q.offer(i);
            while(!q.isEmpty()){
                int node = q.poll();
                for(int j:graph[node]){
                    if(colour[j]!=-1 && colour[j]==colour[node]){
                        return false;
                    }
                    if(colour[j]==-1){
                        colour[j] = colour[node]==1 ? 2:1;
                        q.offer(j);
                    }
                }
            }
        }
        return true;
    }
}