# Matrix Multiplication in NumPy

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two 2-dimensional NumPy arrays **mat1** and **mat2**, find the matrix product of mat1 and mat2.

 **Note:** The given matrices have compatible dimensions for multiplication.

### Example:
```
Input: mat1 = np.array([[1, 2],[3, 4]]), mat2 = np.array([[5, 6],[7, 8]])
Output: [[19 22],[43 50]]
Explanation: The product of the two matrices is:[[1×5 + 2×7, 1×6 + 2×8],[3×5 + 4×7, 3×6 + 4×8]] which gives:[[19 22]
 [43 50]].
``` ```
Input: mat1 = np.array([[2, 1, 3],[1, 0, 2]]), mat2 = np.array([[1, 2],[0, 1],[4, 0]])
Output:[[14 5],[9 2]]
Explanation: The matrix product is:[[2×1 + 1×0 + 3×4, 2×2 + 1×1 + 3×0],[1×1 + 0×0 + 2×4, 1×2 + 0×1 + 2×0]] which evaluates to:[[14 5],[9 2]].
```

## Solution

**Language:** Python  
**Runtime:** 0.4 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T17:58:57.848Z  

```py
class Solution:
    def matrixMultiplication(self, mat1, mat2):
        # code here
        return np.dot(mat1, mat2)
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/matrix-multiplication--132654/1)