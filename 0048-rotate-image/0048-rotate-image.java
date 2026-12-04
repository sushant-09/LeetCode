class Solution {
    private void swap(int[][] matrix, int a, int b, int c, int d){
        int temp = matrix[a][b];
        matrix[a][b]=matrix[c][d];
        matrix[c][d] = temp;
    }
    public void rotate(int[][] matrix) {
        int m=matrix.length, n=matrix[0].length;
        for(int i=0; i<m; i++){
            for(int j=i; j<n; j++){
                swap(matrix, i,j,j,i);
            }
        }
        for(int i=0; i<m; i++){
            int l=0, r=n-1;
            while(l<r){
                swap(matrix,i,l,i,r);
                l++;
                r--;
            }
        }
    }
}