class Solution {
    public boolean searchMatrix(int[][] mat, int x) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
        boolean found=false;
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(mat[i][j]==x)
                {
                    found=true;
                }
            }
        }
        return found;
    }
}
