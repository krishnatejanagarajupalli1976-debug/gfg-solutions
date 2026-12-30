class Solution {
    public ArrayList<ArrayList<Integer>> multiply(int[][] mat1, int[][] mat2) {
        // code here
        ArrayList<ArrayList<Integer>> res=new ArrayList<>();
        int m=mat1.length;
        int n=mat1[0].length;
        int p=mat2.length;
        int q=mat2[0].length;
        int[][] c=new int[m][q];
        if(n==p)
        {
            for(int i=0;i<m;i++)
            {
                for(int j=0;j<q;j++)
                {
                    c[i][j]=0;
                    for(int k=0;k<n;k++)
                    {
                        c[i][j]+=mat1[i][k]*mat2[k][j];
                    }
                }
            }
        }
        for(int i=0;i<m;i++)
        {
            ArrayList<Integer> row=new ArrayList<>();
            for(int j=0;j<q;j++)
            {
                row.add(c[i][j]);
            }
            res.add(row);
        }
        return res;
    }
}