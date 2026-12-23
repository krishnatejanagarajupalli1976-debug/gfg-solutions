class Solution {
    public ArrayList<Integer> boundaryTraversal(int mat[][]) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        int row_start=0,rowend=mat.length-1;
        int col_start=0,colend=mat[0].length-1;
        int cols=0;
        int rows=0;
           for(int i=col_start;i<=colend;i++)
            {
                res.add(mat[row_start][i]);
            }
            row_start++;
            for(int i=row_start;i<=rowend;i++)
            {
                res.add(mat[i][colend]);
            }
            colend--;
            if(row_start<=rowend)
            {
                for(int i=colend;i>=col_start;i--)
                {
                    res.add(mat[rowend][i]);
                }
                rowend--;
            }
            if(col_start<=colend)
            {
                for(int i=rowend;i>=row_start;i--)
                {
                    res.add(mat[i][col_start]);
                }
                col_start++;
            }
        
        return res;
    }
}
