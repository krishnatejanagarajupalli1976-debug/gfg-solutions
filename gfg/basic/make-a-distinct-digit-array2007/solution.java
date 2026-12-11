class Solution {
    public ArrayList<Integer> distDigit(int[] arr) {
        // code here
        boolean[] visited=new boolean[10];
        int digit=0;
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==0) visited[0]=true;
            while(arr[i]>0)
            {
                digit=arr[i]%10;
                arr[i]=arr[i]/10;
                visited[digit]=true;
                
            }
        }
        for(int i=0;i<10;i++)
        {
            if(visited[i])
            res.add(i);
        }
        return res;
        
        
    }
};