class Solution {
    public void interchange(int[][] mat) {
        // code here
        int n=mat.length;
        int m=mat[0].length;
        for(int i=0;i<n;i++)
        {
            int temp=mat[i][0];
            mat[i][0]=mat[i][m-1];
            mat[i][m-1]=temp;
        }
    }
}