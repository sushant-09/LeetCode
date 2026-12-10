class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length, n=grid[0].length;
        int fresh=0;
        Queue<int[]> q = new ArrayDeque<>();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==1){
                    fresh++;
                }
                else if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                }
            }
        }
        int[] dir = new int[]{0,1,0,-1,0};
        int time=0;
        while(!q.isEmpty() && fresh>0){
            int s=q.size();
            while(--s >= 0){
                int [] orange = q.poll();
                int a=orange[0],b=orange[1];
                for(int i=0; i<4; i++){
                    int x=a+dir[i], y=b+dir[i+1];
                    if(x>=0 && y>=0 && x<m && y<n && grid[x][y]==1){
                        grid[x][y]=2;
                        q.offer(new int[]{x,y});
                        fresh--;
                    }
                }
            }
            time++;
        }
        return fresh==0? time:-1;
    }
}