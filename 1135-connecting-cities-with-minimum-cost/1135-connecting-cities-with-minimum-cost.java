class Solution {
    class DSU{
        private int[] parent;
        private int[] size;
        DSU(int n){
            parent = new int[n];
            size=new int[n];
            for(int i=0; i<n; i++){
                parent[i]=i;
                size[i]=1;
            }
        }
        public int find(int a){
            if(parent[a]==a){
                return a;
            }
            return parent[a]=find(parent[a]);
        }
        public boolean union(int a, int b){
            int pa=find(a), pb=find(b);
            if(pa==pb){
                return false;
            }
            if(size[pa]>size[pb]){
                parent[pb]=pa;
                size[pa]+=size[pb];
            }
            else{
                parent[pa]=pb;
                size[pb]+=size[pa];
            }
            return true;
        }
    }
    public int minimumCost(int n, int[][] connections) {
        Arrays.sort(connections,(a,b)->Integer.compare(a[2],b[2]));
        int cost=0, count=0;
        DSU dsu = new DSU(n+1);
        for(int[] conn:connections){
            int u=conn[0], v=conn[1], wt=conn[2];
            if(dsu.union(u,v)){
                cost+=wt;
                count++;
            }
        }
        return count==n-1?cost:-1;
    }
}