class Solution {
    static ArrayList<Integer> diagView(int mat[][]) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        // int col_start=0,colend=mat[0].length-1;
        // int row_start=0,rowend=mat.length-1;
        int n=mat.length;
        for(int d=0;d<2*n-1;d++)
        {
            for(int j=0;j<n;j++)
            {
                int i=d-j;
                if(i>=0 && i<n) res.add(mat[j][i]);
            }
        }
        return res;
        
    }
}
