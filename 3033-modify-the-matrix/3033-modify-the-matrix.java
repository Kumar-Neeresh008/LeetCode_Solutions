class Solution {
    public int[][] modifiedMatrix(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[] max=new int[matrix[0].length];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                max[i]=Math.max(matrix[j][i],max[i]);
            }
        }
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(matrix[j][i]==-1){
                    matrix[j][i]=max[i];
                }
            }
        }
        return matrix;
    }
}