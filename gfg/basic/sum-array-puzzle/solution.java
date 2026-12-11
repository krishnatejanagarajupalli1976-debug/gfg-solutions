class Solution {
    public void sumArray(int[] arr) {
        // code here
        int sum=0;
        int resum=0;
        for(int i=0;i<arr.length;i++)
        {
            sum+=arr[i];
        }
        for(int i=0;i<arr.length;i++)
        {
            resum=sum;
            resum-=arr[i];
            arr[i]=resum;
        }
    }
}