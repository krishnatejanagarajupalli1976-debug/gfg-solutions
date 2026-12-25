# Search in Row-Wise Sorted Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a row-wise sorted 2D matrix **mat[][]** and an integer **x,** find whether element x is present in the matrix. **Examples :** 

```
Input: mat[][] = [[3, 4, 9],[2, 5, 6],[9, 25, 27]], x = 9
Output: true
Explanation: 9 is present in the matrix, so the output is true.

``` ```
Input: mat[][] = [[19, 22, 27, 38, 55, 67]], x = 56
Output: false
Explanation: 56 is not present in the matrix, so the output is false.

``` ```
Input: mat[][] = [[1, 2, 9],[65, 69, 75]], x = 91
Output: false
Explanation: 91 is not present in the matrix.
```

## Solution

**Language:** Java  
**Runtime:** 1.77 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:39:39.871Z  

```java
class Solution {
    public boolean searchRowMatrix(int[][] mat, int x) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(mat[i][j]==x)
                return true;
            }
        }
        return false;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/search-in-a-row-wise-sorted-matrix/1)