class Solution {
    class DSU{
        private int[] parent;
        private int[] size;
        DSU(int n){
            parent = new int[n];
            size= new int[n];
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
        public boolean union(int u, int v){
            int pu=find(u), pv=find(v);
            if(pu == pv){
                return false;
            }
            if(size[pu]>size[pv]){
                parent[pv]=pu;
                size[pu]++;
            } else{
                parent[pu]=pv;
                size[pv]++;
            }
            return true;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n=edges.length;
        DSU dsu = new DSU(edges.length+1);
        for(int[] edge:edges){
            int u=edge[0], v=edge[1];
            if(dsu.union(u,v)==false){
                return edge;
            }
        }
        return new int[]{};
    }
}