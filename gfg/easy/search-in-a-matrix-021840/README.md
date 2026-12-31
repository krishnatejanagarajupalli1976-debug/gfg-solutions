# Search in Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a 2D integer array **mat[][]** and a number  **x**, find whether element x is present in the matrix or not.

 **Examples:** 

```
Input: mat[][] = [[6, 23, 21], [4, 45, 32], [69, 11, 87]], x = 32
Output: true
Explanation: 32 is present in the matrix.

``` ```
Input: mat[][] = [[14, 34, 23, 95, 43, 28]], x = 55
Output: false
Explanation: 55 is not present in the matrix.

``` ```
Input: mat[][] = [[87, 9, 99], [101, 3, 111]], x = 101
Output: true
Explanation: 101 is present in the matrix.
```

## Solution

**Language:** Java  
**Runtime:** 0.45 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T15:54:37.244Z  

```java
class Solution {
    public boolean searchMatrix(int[][] mat, int x) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
        boolean found=false;
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(mat[i][j]==x)
                {
                    found=true;
                }
            }
        }
        return found;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/search-in-a-matrix--021840/1)