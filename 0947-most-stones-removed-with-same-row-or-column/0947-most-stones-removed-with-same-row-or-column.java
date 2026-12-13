class Solution {
    class DSU{
        private int[] parent, size;
        DSU(int n){
            parent = new int[n];
            size=new int[n];
            for(int i=0; i<n; i++){
                parent[i]=i;
                size[i]=1;
            }
        }
        private int find(int u){
            if(parent[u]==u){
                return u;
            }
            return parent[u]=find(parent[u]);
        }
        public boolean union (int u, int v){
            int pu=find(u), pv=find(v);
            if(pu==pv){
                return false;
            }
            if(size[pu]>size[pv]){
                parent[pv]=pu;
                size[pu] += size[pv];
            }
            else{
                parent[pu]=pv;
                size[pv] += size[pu];
            }
            return true;
        }
    }
    public int removeStones(int[][] stones) {
        int n=stones.length;
        List<int[]> edges = new ArrayList<>();
        for(int i=0; i<n; i++){
            int x=stones[i][0], y=stones[i][1];
            for(int j=i+1; j<n; j++){
                if(stones[j][0]==x || stones[j][1]==y){
                    edges.add(new int[]{i,j});
                }
            }
        }
        DSU dsu = new DSU(n);
        int count=0;
        for(int[] edge: edges){
            if(dsu.union(edge[0],edge[1])){
                count++;
            }
        }
        return count;
    }
}