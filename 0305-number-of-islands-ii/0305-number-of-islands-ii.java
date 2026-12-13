class Solution {
    class DSU{
        public int[] parent, size;
        DSU(int n){
            parent = new int[n];
            size=new int[n];
            for(int i=0; i<n; i++){
                parent[i]=-1;
                size[i]=1;
            }
        }
        public int find(int u){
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
    public List<Integer> numIslands2(int m, int n, int[][] positions) {
        DSU dsu = new DSU (m*n);
        int count=0;
        int[] dir= new int[]{0,-1,0,1,0};
        List<Integer> res = new ArrayList<>();
        for(int[] cell:positions){
            int x=cell[0], y=cell[1];
            int curr=x*n+y;
            if(dsu.parent[curr]!=-1){
                res.add(count);
                continue;
            }
            dsu.parent[curr]=curr;
            count++;
            for(int i=0; i<4; i++){
                int dx=x+dir[i], dy=y+dir[i+1];
                if(dx>=0 && dy>=0 && dx<m && dy<n){
                    int next=dx*n+dy;
                    if(dsu.parent[next] != -1){
                        if(dsu.union(curr,next)){
                            count--;
                        }
                    }
                }
            }
            res.add(count);
        }
        return res;
    }
}