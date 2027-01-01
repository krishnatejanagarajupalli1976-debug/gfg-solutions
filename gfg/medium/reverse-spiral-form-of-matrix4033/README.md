# Reverse Spiral Form of Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a matrix **mat[][]**, return its elements in reverse spiral order.

 **Note:** Reverse spiral order starts from the center of the matrix (or the closest valid center for even dimensions) and moves outward in a spiral.

 **Examples :** 

```
Input: mat[][] = [[9, 8, 7], [6, 5, 4], [3, 2, 1]] 
 
Output: [5, 6, 3, 2, 1, 4, 7, 8, 9]
Explanation: Spiral form of the matrix in reverse order starts from the centre and goes outward.

``` ```
Input: mat[][] = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15, 16]]
 
Output: [10, 11, 7, 6, 5, 9, 13, 14, 15, 16, 12, 8, 4, 3, 2, 1]
Explanation: 
  
```

## Solution

**Language:** Java  
**Runtime:** 1.21 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T17:22:25.146Z  

```java
class Solution {
    public List<Integer> reverseSpiral(int[][] mat) {
        ArrayList<Integer> res = new ArrayList<>();

        int row_start = 0, rowend = mat.length - 1;
        int col_start = 0, colend = mat[0].length - 1;

        while (row_start <= rowend && col_start <= colend) {

            for (int i = col_start; i <= colend; i++) {
                res.add(mat[row_start][i]);
            }
            row_start++;

            for (int i = row_start; i <= rowend; i++) {
                res.add(mat[i][colend]);
            }
            colend--;

            if (row_start <= rowend) {
                for (int i = colend; i >= col_start; i--) {
                    res.add(mat[rowend][i]);
                }
                rowend--;
            }

            if (col_start <= colend) {
                for (int i = rowend; i >= row_start; i--) {
                    res.add(mat[i][col_start]);
                }
                col_start++;
            }
        }

        Collections.reverse(res);
        return res;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reverse-spiral-form-of-matrix4033/1)