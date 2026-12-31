# Search a 2D Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an `m x n` integer matrix `matrix` with the following two properties:

- Each row is sorted in non-decreasing order.
- The first integer of each row is greater than the last integer of the previous row.

Given an integer `target`, return `true` *if* `target` *is in* `matrix` *or* `false` *otherwise*.

You must write a solution in `O(log(m * n))` time complexity.

 

Original
Java
 **Example 1:** 

```
Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
Output: true

```

 **Example 2:** 

```
Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
Output: false

```

 

 **Constraints:** 

- `m == matrix.length`
- `n == matrix[i].length`
- `1 <= m, n <= 100`
- `-104 <= matrix[i][j], target <= 104`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 43.6 MB (beats 20.34%)  
**Submitted:** 2026-12-31T16:46:36.956Z  

```java
class Solution {
    public boolean searchMatrix(int[][] mat, int x) {
        // code here
        int rows=mat.length;
        int cols=mat[0].length;
        int start=0,end=rows*cols-1;
        while(start<=end)
        {
            int mid=start+(end-start)/2;
            int row=mid/cols;
            int col=mid%cols;
            int element=mat[row][col];
            if(element==x)
            {
                return true;
            }
            else if(element>x)
            {
                end=mid-1;
            }
            else
            {
                start=mid+1;
            }
        }
        return false;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/search-a-2d-matrix/)