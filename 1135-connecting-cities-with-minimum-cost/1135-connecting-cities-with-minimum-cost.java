class Solution {
    class DSU{

        private int[] parent;
        private int[] size;

        DSU(int n){
            parent = new int[n];
            for(int i=0; i<n; i++){
                parent[i]=i;
            }
            size = new int[n];
            Arrays.fill(size,1);
        }
        
        public int find(int node){
            if(parent[node]==node){
                return node;
            }
            return parent[node] = find(parent[node]);
        }

        public boolean union(int u, int v){
            int pu=find(u), pv=find(v);
            if(pu==pv){
                return false;
            }
            if(size[pu]>size[pv]){
                parent[pv]=parent[pu];
                size[pu] += size[pv];
            }
            else{
                parent[pu]=parent[pv];
                size[pv] += size[pu];
            }
            return true;
        }

    }
    public int minimumCost(int n, int[][] connections) {
        Arrays.sort(connections,(a,b)->Integer.compare(a[2],b[2]));
        int cost=0, count=0;
        DSU dsu = new DSU(n+1);
        for(int[] connection : connections){
            int u=connection[0], v=connection[1], wt=connection[2];
            if(dsu.union(u,v)){
                cost += wt;
                count++;
            }
        }
        return count==n-1?cost:-1;
    }
}