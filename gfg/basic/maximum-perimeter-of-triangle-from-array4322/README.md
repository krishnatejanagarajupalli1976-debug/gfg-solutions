# Maximum Perimeter of Triangle

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]**  of positive integers. Find out the maximum perimeter of the triangle from the array.

 **Examples:** 

```
Input: arr[] = [6, 1, 6, 5, 8, 4]
Output: 20
Explanation: Triangle formed by  8,6 & 6. Thus perimeter 20.

```

```
Input: arr[] = [7, 55, 20, 1, 4, 33, 12]
Output:  -1
Explanation:As the triangle is not possible because the condition: the sum of two sides should be greater than third is not fulfilled here.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T15:57:31.495Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-perimeter-of-triangle-from-array4322/1)