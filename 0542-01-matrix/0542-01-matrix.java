class Solution {
    public int[][] updateMatrix(int[][] mat) {
        Queue<int[]> q = new ArrayDeque<>();
        int m=mat.length, n=mat[0].length;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(mat[i][j]==0){
                    q.offer(new int[]{i,j});
                }
                else{
                    mat[i][j]=Integer.MAX_VALUE;
                }
            }
        }
        int[] dir = new int[]{0,1,0,-1,0};
        while(!q.isEmpty()){
            int[] node = q.poll();
            int a=node[0], b=node[1];
            for(int i=0; i<4; i++){
                int x=a+dir[i], y=b+dir[i+1];
                if(x>=0 && y>=0 && x<m && y<n && mat[x][y]>1+mat[a][b]){
                    mat[x][y]=1+mat[a][b];
                    q.offer(new int[]{x,y});
                }
            }
        }
        return mat;
    }
}