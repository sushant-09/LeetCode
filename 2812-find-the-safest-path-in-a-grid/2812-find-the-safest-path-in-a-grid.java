class Solution {
    public int maximumSafenessFactor(List<List<Integer>> grid) {
        int m=grid.size(), n=grid.get(0).size();
        Queue<int[]> q = new ArrayDeque<>();
        int[][] manhattan = new int[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid.get(i).get(j)==1){
                    q.offer(new int[]{i,j});
                    manhattan[i][j]=0;
                }
                else{
                    manhattan[i][j]=Integer.MAX_VALUE;
                }
            }
        }
        int[] dir = new int[]{0,1,0,-1,0};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int a=curr[0], b=curr[1];
            for(int i=0; i<4; i++){
                int x=a+dir[i], y=b+dir[i+1];
                if(x>=0 && y>=0 && x<m && y<n && manhattan[x][y]>1+manhattan[a][b]){
                    manhattan[x][y]=1+manhattan[a][b];
                    q.offer(new int[]{x,y});
                }
            }
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(b[0],a[0]));
        int[][] costs = new int[m][n];
        for(int i=0; i<m; i++){
            Arrays.fill(costs[i],Integer.MIN_VALUE);
        }
        costs[0][0]=manhattan[0][0];
        pq.offer(new int[]{costs[0][0],0,0});
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int cost=curr[0], a=curr[1], b=curr[2];
            for(int i=0; i<4; i++){
                int x=a+dir[i], y=b+dir[i+1];
                if(x>=0 && y>=0 && x<m && y<n && costs[x][y] < Math.min(manhattan[x][y],costs[a][b])){
                    costs[x][y] = Math.min(manhattan[x][y],costs[a][b]);
                    pq.offer(new int[]{costs[x][y],x,y});
                }
            }
        }
        return costs[m-1][n-1];
    }
}