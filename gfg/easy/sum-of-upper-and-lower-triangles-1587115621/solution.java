class Solution {
    public ArrayList<Integer> sumTriangles(int mat[][]) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        int sumu=0,lsum=0;
        //upper triangle matrix
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[0].length;j++)
            {
                if(i<=j)
                {
                    sumu+=mat[i][j];
                }
            }
        }
        res.add(sumu);
        
        //lower triangle matrix
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[0].length;j++)
            {
                if(i>=j)
                {
                    lsum+=mat[i][j];
                }
            }
        }
        res.add(lsum);
        return res;
        
        
    }
}