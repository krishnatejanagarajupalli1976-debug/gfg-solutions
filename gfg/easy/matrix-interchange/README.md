# Interchange First and Last Columns

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a 2D matrix **mat[][]**, swap the elements of the first column with the elements of the last column. Return the modified matrix.

 **Examples:** 

```
Input: mat[][] = [[1, 2, 3, 4], [4, 3, 2, 1], [6, 7, 8, 9]]
Output: [[4, 2, 3, 1], [1, 3, 2, 4], [9, 7, 8, 6]]
Explanation:

``` ```
Input: mat[][] = [[9, 8, 7], [4, 5, 6], [1, 2, 3]]
Output: [[7, 8, 9], [6, 5, 4], [3, 2, 1]] 
Explanation: 

```

## Solution

**Language:** Java  
**Runtime:** 0.42 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T17:53:18.161Z  

```java
class Solution {
    public void interchange(int[][] mat) {
        // code here
        int n=mat.length;
        int m=mat[0].length;
        for(int i=0;i<n;i++)
        {
            int temp=mat[i][0];
            mat[i][0]=mat[i][m-1];
            mat[i][m-1]=temp;
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/matrix-interchange/1)