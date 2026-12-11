class Solution {
    public int swimInWater(int[][] grid) {
        int m=grid.length, n=grid[0].length;
        int[][] costs = new int[m][n];
        for(int i=0; i<m; i++){
            Arrays.fill(costs[i],Integer.MAX_VALUE);
        }
        costs[0][0]=grid[0][0];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        pq.offer(new int[]{costs[0][0],0,0});
        int[] dir=new int[]{0,1,0,-1,0};
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int cost = curr[0], a = curr[1], b= curr[2];
            if(a==m-1 && b==n-1) return cost;
            for(int i=0; i<4; i++){
                int x=a+dir[i], y=b+dir[i+1];
                if(x>=0 && y>=0 && x<m && y<n && costs[x][y] > Math.max(cost,grid[x][y])){
                    costs[x][y] = Math.max(costs[a][b],grid[x][y]);
                    pq.offer(new int[]{costs[x][y],x,y});
                }
            }
        }
        return costs[m-1][n-1];
    }
}