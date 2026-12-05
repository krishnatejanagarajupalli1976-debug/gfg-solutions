class Solution:
    def maxSum(self, arr, x):
        # code here
        left=0
        right=0
        sum=0
        maxsum=0
        while right<len(arr):
            sum+=arr[right]
            while sum>x:
                sum=sum-arr[left]
                left+=1
            maxsum=max(maxsum,sum)
            right+=1
        return maxsum