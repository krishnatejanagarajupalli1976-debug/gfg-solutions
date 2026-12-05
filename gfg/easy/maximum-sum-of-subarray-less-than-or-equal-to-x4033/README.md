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

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T13:41:45.403Z  

```java
class Solution {
    public int maxSum(int[] arr, int x) {
        int sum = 0;
        int maxsum = 0;
        int left = 0;
        int right = 0;

        while (right < arr.length) {
            sum += arr[right];

            while (sum > x) {
                sum -= arr[left];
                left++;
            }

            maxsum = Math.max(maxsum, sum);
            right++;
        }

        return maxsum;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-sum-of-subarray-less-than-or-equal-to-x4033/1)