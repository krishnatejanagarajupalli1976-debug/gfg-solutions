class Solution {
    public static int[] rowSum(int mat[][]) {
        // Code here
        int m=mat.length;
        int n=mat[0].length;
        int k=0;
        int[] sum=new int[m];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                sum[k]+=mat[i][j];
            }
            k++;
        }
        return sum;
    }
}