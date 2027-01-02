class Solution {
    public ArrayList<Integer> spirallyTraverse(int[][] mat) {
        // code here
        ArrayList<Integer> li=new ArrayList<>();
        int rowstart=0,rowend=mat.length-1;
        int colstart=0,colend=mat[0].length-1;
        while(rowstart<=rowend && colstart<=colend)
        {
            for(int i=colstart;i<=colend;i++)
            {
                li.add(mat[rowstart][i]);
            }
            rowstart++;
            for(int i=rowstart;i<=rowend;i++)
            {
                li.add(mat[i][colend]);
            }
            colend--;
            if(rowstart<=rowend){
                for(int i=colend;i>=colstart;i--)
                {
                    li.add(mat[rowend][i]);
                }
                rowend--;
            }
            if(colstart<=colend)
            {
                for(int i=rowend;i>=rowstart;i--)
                {
                    li.add(mat[i][colstart]);
                }
                colstart++;
            }

        }
        return li;

    }
}