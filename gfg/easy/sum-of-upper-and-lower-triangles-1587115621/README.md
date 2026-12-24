# Sum of upper and lower triangles

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a square matrix **mat[][]**, return an array of two elements containing two values: the sum of Upper Triangle elements and the sum of Lower Triangle elements. Upper Triangle consists of elements on the diagonal and above it. The lower triangle consists of elements on the diagonal and below it. 

 **Examples:** 

```
Input: mat[][] = [[6, 5, 4], [1, 2, 5], [7, 9, 7]]
Output: [29, 32]
Explanation:
Upper triangular matrix:
6 5 4
  2 5
    7
Sum of these elements is 6 + 5 + 4 + 2 + 5 + 7 = 29.
Lower triangular matrix:
6
1 2
7 9 7
Sum of these elements is 6 + 1 + 2 + 7 + 9 + 7 = 32.
``` ```
Input: mat[][] = [[1, 2], [3, 4]]
Output: [7, 8]
Explanation: 
Upper triangular matrix:
1 2
  4
Sum of these elements are 1 + 2 + 4 = 7.
Lower triangular matrix:
1
3 4
Sum of these elements are 1 + 3 + 4 = 8.
```

## Solution

**Language:** Java  
**Runtime:** 0.39 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T15:14:44.438Z  

```java
class Solution {
    public ArrayList<Integer> sumTriangles(int mat[][]) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        int sumu=0,lsum=0;
        //upper triangle matrix
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[0].length;j++)
            {
                if(i<=j)
                {
                    sumu+=mat[i][j];
                }
            }
        }
        res.add(sumu);
        
        //lower triangle matrix
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[0].length;j++)
            {
                if(i>=j)
                {
                    lsum+=mat[i][j];
                }
            }
        }
        res.add(lsum);
        return res;
        
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-upper-and-lower-triangles-1587115621/1)