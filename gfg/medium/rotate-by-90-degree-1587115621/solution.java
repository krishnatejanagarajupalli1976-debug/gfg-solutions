class Solution {
    public void rotateMatrix(int[][] mat) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
        int[][] matrix=new int[n][m];
        
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                matrix[j][i] = mat[i][j];
            }
        }
        int bottom=matrix.length-1;
        int top=0;
        while(top<bottom)
        {
            
                int[] temp=matrix[top];
                matrix[top]=matrix[bottom];
                matrix[bottom]=temp;
            
            top++;
            bottom--;
        }
         for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                mat[i][j] = matrix[i][j];
            }
        }
    }
}