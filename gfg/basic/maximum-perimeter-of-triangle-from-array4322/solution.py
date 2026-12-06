class Solution:
    def maxPerimeter(self, arr):
        #code here.
        arr.sort()
        i=len(arr)-1
        while i>=2:
            if arr[i-1]+arr[i-2]>arr[i]:
                return arr[i-1]+arr[i-2]+arr[i]
            else:
                i-=1
        return -1