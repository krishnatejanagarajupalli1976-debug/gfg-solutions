class Solution {
    public int[][] sortedMatrix(int mat[][]) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
        int[] arr=new int[m*n];
        int k=0;
        //converting matrix into array
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                arr[k]=mat[i][j];
                k++;
            }
        }
        k=0;
        Arrays.sort(arr);
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                mat[i][j]=arr[k];
                k++;
            }
        }
        return mat;
        
        
    }
};