class Solution {
    public static int[] colSum(int mat[][]) {
        // Code Here
        int m=mat.length;
        int n=mat[0].length;
        //int k=0;
        int[] sum=new int[n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                sum[j]+=mat[i][j];
            }
        }
        return sum;
    }
}