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
    public int earliestAcq(int[][] logs, int n) {
        Arrays.sort(logs,(a,b)->Integer.compare(a[0],b[0]));
        int count=0;
        DSU dsu = new DSU(n);
        for(int[] log:logs){
            if(dsu.union(log[1],log[2])){
                count++;
                if(count==n-1){
                    return log[0];
                }
            }
        }
        return -1;
    }
}