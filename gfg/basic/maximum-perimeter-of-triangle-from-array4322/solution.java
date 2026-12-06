class Solution {
    public int maxPerimeter(int[] arr) {
        // code here
        Arrays.sort(arr);
        int i=arr.length-1;
        while(i>=2)
        {
            if(arr[i-2]+arr[i-1]>arr[i])
            {
                return arr[i-1]+arr[i]+arr[i-2];
            }
            else
            {
                i--;
            }
        }
        return -1;
    }
}