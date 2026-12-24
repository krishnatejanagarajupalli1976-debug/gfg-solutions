# Sort Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a square matrix mat[][] , sort all the elements of the matrix in non-decreasing order and return the resulting matrix.

 **Examples:** 

```
Input: mat[][] = [[10, 20, 30, 40], [15, 25, 35, 45], [27, 29, 37, 48], [32, 33, 39, 50]]
Output: [[10, 15, 20, 25], [27, 29, 30, 32], [33, 35, 37, 39], [40, 45, 48, 50]]
Explanation: Sorting the matrix gives this result:

``` ```
Input: mat[][] = [[1, 5, 3], [2, 8, 7], [4, 6, 9]]
Output: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Explanation: Sorting the matrix gives this result:

```

## Solution

**Language:** Java  
**Runtime:** 0.34 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T15:46:37.908Z  

```java
class Solution {
    public int[][] sortedMatrix(int mat[][]) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
        int[] arr=new int[m*n];
        int k=0;
        //converting matrix into array
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                arr[k]=mat[i][j];
                k++;
            }
        }
        k=0;
        Arrays.sort(arr);
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                mat[i][j]=arr[k];
                k++;
            }
        }
        return mat;
        
        
    }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sorted-matrix2333/1)