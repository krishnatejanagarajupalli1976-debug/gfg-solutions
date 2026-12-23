# Matrix Boundary Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a matrix **mat[][]**. Return the boundary traversal on the matrix in a clockwise manner starting from the first row of the matrix. **Examples:** 

```
Input: mat[][] = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15,16]]
Output: [1, 2, 3, 4, 8, 12, 16, 15, 14, 13, 9, 5]
Explanation: The boundary traversal is: [1, 2, 3, 4, 8, 12, 16, 15, 14, 13, 9, 5]

``` ```
Input:mat[][] = [[12, 11, 10, 9], [8, 7, 6, 5], [4, 3, 2, 1]]
Output: [12, 11, 10, 9, 5, 1, 2, 3, 4, 8]
Explanation: The boundary traversal is: [12, 11, 10, 9, 5, 1, 2, 3, 4, 8]
``` ```
Input:mat[][] = [[12, 11], [4, 3]] 
Output: [12, 11, 3, 4]
Explanation: The boundary traversal is: [12, 11, 3, 4]

```

## Solution

**Language:** Java  
**Runtime:** 3.05 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T17:20:59.660Z  

```java
class Solution {
    public ArrayList<Integer> boundaryTraversal(int mat[][]) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        int row_start=0,rowend=mat.length-1;
        int col_start=0,colend=mat[0].length-1;
        int cols=0;
        int rows=0;
           for(int i=col_start;i<=colend;i++)
            {
                res.add(mat[row_start][i]);
            }
            row_start++;
            for(int i=row_start;i<=rowend;i++)
            {
                res.add(mat[i][colend]);
            }
            colend--;
            if(row_start<=rowend)
            {
                for(int i=colend;i>=col_start;i--)
                {
                    res.add(mat[rowend][i]);
                }
                rowend--;
            }
            if(col_start<=colend)
            {
                for(int i=rowend;i>=row_start;i--)
                {
                    res.add(mat[i][col_start]);
                }
                col_start++;
            }
        
        return res;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/boundary-traversal-of-matrix-1587115620/1)