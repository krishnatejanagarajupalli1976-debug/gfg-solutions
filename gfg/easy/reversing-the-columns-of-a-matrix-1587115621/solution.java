class Solution {
    // Function to reverse the columns of a matrix.
    static void reverseCol(int mat[][]) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
        for(int i=0;i<m;i++)
        {
            int left=0;
            int right=n-1;
            while(left<right)
            {
                int temp=mat[i][left];
                mat[i][left]=mat[i][right];
                mat[i][right]=temp;
            
            left++;
            right--;
        }
        }
    }
}
