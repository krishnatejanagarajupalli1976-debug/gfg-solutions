# Multiply 2 Matrices

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two square matrices **mat1[][]** and **mat2[][]**. Multiply these two matrices and return the resulting matrix.

 **Examples:** 

```
Input: mat1[][] = [[1, 1, 1], [1, 1, 1], [1, 1, 1]], mat2[][] = [[1, 1, 1], [1, 1, 1], [1, 1, 1]]
Output: [[3, 3, 3], [3, 3, 3], [3, 3, 3]]
Explanation: After multiplying mat1 and mat2 we get the resulting matrix equal to [[3, 3, 3], [3, 3, 3], [3, 3, 3]].
``` ```
Input: mat1[][] = [[1, 2], [3, 4]], mat2[][] = [[4, 3], [2, 1]]
Output: [[8, 5], [20, 13]]
Explanation: After multiplying mat1 and mat2 we get the resulting matrix equal to [[8, 5], [20, 13]]
```

## Solution

**Language:** Java  
**Runtime:** 0.74 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T17:22:36.946Z  

```java
class Solution {
    public ArrayList<ArrayList<Integer>> multiply(int[][] mat1, int[][] mat2) {
        // code here
        ArrayList<ArrayList<Integer>> res=new ArrayList<>();
        int m=mat1.length;
        int n=mat1[0].length;
        int p=mat2.length;
        int q=mat2[0].length;
        int[][] c=new int[m][q];
        if(n==p)
        {
            for(int i=0;i<m;i++)
            {
                for(int j=0;j<q;j++)
                {
                    c[i][j]=0;
                    for(int k=0;k<n;k++)
                    {
                        c[i][j]+=mat1[i][k]*mat2[k][j];
                    }
                }
            }
        }
        for(int i=0;i<m;i++)
        {
            ArrayList<Integer> row=new ArrayList<>();
            for(int j=0;j<q;j++)
            {
                row.add(c[i][j]);
            }
            res.add(row);
        }
        return res;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/multiply-2-matrices4144/1)