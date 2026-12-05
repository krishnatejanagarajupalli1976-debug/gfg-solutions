# Max Subarray Sum Limited by X

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array  **arr[]**  of integers and a number  **x**, find the sum of subarray having a maximum sum less than or equal to the given value of  **x**.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4, 5], x = 11 
Output: 10
Explanation: Subarray having maximum sum is [1, 2, 3, 4].
```

```
Input: arr[] = [2, 4, 6, 8, 10], x = 7 
Output: 6
Explanation: Subarray having maximum sum is [2, 4] or [6].
```

## Solution

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T13:46:14.270Z  

```py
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-sum-of-subarray-less-than-or-equal-to-x4033/1)