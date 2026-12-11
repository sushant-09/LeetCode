class Solution {
    public int maximumMinimumPath(int[][] heights) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(b[0],a[0]));
        pq.offer(new int[]{heights[0][0],0,0});
        int m=heights.length, n=heights[0].length;
        int[] dir = new int[]{0,-1,0,1,0};
        int[][] dists = new int[m][n];
        for(int i=0; i<m; i++){
            Arrays.fill(dists[i],Integer.MIN_VALUE);
        }
        dists[0][0]=heights[0][0];
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int effort = curr[0], a=curr[1], b=curr[2];
            for(int i=0; i<4; i++){
                int x=a+dir[i], y=b+dir[i+1];
                if(x>=0 && y>=0 && x<m && y<n && dists[x][y] < Math.min(effort,heights[x][y])){
                    dists[x][y] = Math.min(effort,heights[x][y]);
                    pq.offer(new int[]{dists[x][y],x,y});
                }
            }
        }
        return dists[m-1][n-1];
    }
}