# Rotate by 90 degree

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a square matrix **mat[][]**. The task is to rotate it by 90 degrees in an anti-clockwise direction without using any extra space.   **Examples:** 

```
Input: mat[][] = [[0, 1, 2], [3, 4, 5], [6, 7, 8]] 
Output: [[2, 5, 8], [1, 4, 7], [0, 3, 6]]
``` ```
Input: mat[][] = [[1, 2], [3, 4]]
Output: [[2, 4], [1, 3]]

```

## Solution

**Language:** Java  
**Runtime:** 1.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T17:07:41.005Z  

```java
class Solution {
    public void rotateMatrix(int[][] mat) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
        int[][] matrix=new int[n][m];
        
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                matrix[j][i] = mat[i][j];
            }
        }
        int bottom=matrix.length-1;
        int top=0;
        while(top<bottom)
        {
            
                int[] temp=matrix[top];
                matrix[top]=matrix[bottom];
                matrix[bottom]=temp;
            
            top++;
            bottom--;
        }
         for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                mat[i][j] = matrix[i][j];
            }
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/rotate-by-90-degree-1587115621/1)