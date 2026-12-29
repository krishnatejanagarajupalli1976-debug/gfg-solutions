class Solution {
    public int maxZeros(int[][] arr) {
        // code here
        int m=arr.length;
        int n=arr[0].length;
        int count=0;
        int ans=-1;
        int max=0;
        for(int j=0;j<n;j++)
        {
            count=0;
            
            for(int i=0;i<m;i++)
            {
            if(arr[i][j]==0)
            {
                count++;
            }
            }
            if(count>max)
            {
                max=count;
                ans=j;
            }
        
        }
        return ans;
    }
}