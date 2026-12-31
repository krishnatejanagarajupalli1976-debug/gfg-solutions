class Solution {
    public boolean searchMatrix(int[][] mat, int x) {
        // code here
        int rows=mat.length;
        int cols=mat[0].length;
        int start=0,end=rows*cols-1;
        while(start<=end)
        {
            int mid=start+(end-start)/2;
            int row=mid/cols;
            int col=mid%cols;
            int element=mat[row][col];
            if(element==x)
            {
                return true;
            }
            else if(element>x)
            {
                end=mid-1;
            }
            else
            {
                start=mid+1;
            }
        }
        return false;
        
    }
}