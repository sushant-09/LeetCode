class Solution {
    private int[][] dir = {
        {-1,-1}, {-1,0}, {-1,1},
        {0,-1},           {0,1},
        {1,-1}, {1,0}, {1,1}
    };
    public int shortestPathBinaryMatrix(int[][] grid) {
        Queue<int[]> q = new ArrayDeque<>();
        int m=grid.length, n=grid[0].length;
        if(grid[0][0]!=0 || grid[m-1][n-1]!=0) return -1;
        q.offer(new int[]{0,0});
        int dist=1;
        grid[0][0]=1;
        while(!q.isEmpty()){
            int s=q.size();
            for(int j=0; j<s; j++){
                int[] curr = q.poll();
                int a=curr[0], b=curr[1];
                if(a==m-1 && b==n-1) return dist;
                for(int i=0; i<8; i++){
                    int x=a+dir[i][0], y=b+dir[i][1];
                    if(x>=0 && y>=0 && x<m && y<n && grid[x][y]==0){
                        grid[x][y]=1;
                        q.offer(new int[]{x,y});
                    }
                }
            }
            dist++;
        }
        return -1;
    }
}