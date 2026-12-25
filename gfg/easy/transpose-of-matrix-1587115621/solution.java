class Solution {
    public int[][] transpose(int[][] mat) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
                int[][] matrix=new int[n][m];

        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                matrix[j][i]=mat[i][j];
            }
        }
        return matrix;
    }
}