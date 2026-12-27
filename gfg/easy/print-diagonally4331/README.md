# Matrix Diagonal Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Give a square matrix **mat[][]**, return all the elements of its anti-diagonals from top to bottom.

 **Examples :** 

```
Input: mat[][] = [[1, 2], [3, 4]]
Output: [1, 2, 3, 4]
Explanation: 

``` ```
Input: mat[][] = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Output: [1, 2, 4, 3, 5, 7, 6, 8, 9]
Explanation: 

```

## Solution

**Language:** Java  
**Runtime:** 0.39 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T17:13:04.576Z  

```java
class Solution {
    static ArrayList<Integer> diagView(int mat[][]) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        // int col_start=0,colend=mat[0].length-1;
        // int row_start=0,rowend=mat.length-1;
        int n=mat.length;
        for(int d=0;d<2*n-1;d++)
        {
            for(int j=0;j<n;j++)
            {
                int i=d-j;
                if(i>=0 && i<n) res.add(mat[j][i]);
            }
        }
        return res;
        
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-diagonally4331/1)