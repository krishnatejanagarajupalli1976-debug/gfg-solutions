class Solution {
    void interchangeRows(int[][] mat) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
            int top=0;
          int  bottom=m-1;
            while(top<bottom)
            {
                for(int i=0;i<n;i++)
        {
        
                int temp=mat[top][i];
                mat[top][i]=mat[bottom][i];
                mat[bottom][i]=temp;
        }
            
            top++;
            bottom--;
        }
    }
}