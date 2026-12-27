class Solution {
    public void middleSwap(int[][] mat) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
        //row swap
            int[] temp=mat[1];
            mat[1]=mat[2];
            mat[2]=temp;
        //column swap
        for(int i=0;i<4;i++)
        {
            int temp1=mat[i][1];
            mat[i][1]=mat[i][2];
            mat[i][2]=temp1;
        }
        
        
    }
}