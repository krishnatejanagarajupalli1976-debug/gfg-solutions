# Matrix Snake Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a matrix **mat[][]** of size **n x n**. Print the elements of the matrix in the snake like pattern depicted below. 

 **Examples :** 

```
Input: n = 3, mat[][] = [[45, 48, 54], [21, 89, 87], [70, 78, 15]]
Output: [45, 48, 54, 87, 89, 21, 70, 78, 15] 
Explanation: Printing it in snake pattern will lead to the output as [45, 48, 54, 87, 89, 21, 70, 78, 15.
``` ```
Input: n = 2, mat[][] = [[1, 2], [3, 4]]
Output: [1, 2, 4, 3] 
Explanation: Printing it in snake pattern will give output as [1, 2, 4, 3].
```

## Solution

**Language:** Java  
**Runtime:** 4.28 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T17:33:38.587Z  

```java

class Solution {
    static ArrayList<Integer> snakePattern(int matrix[][]) {
        ArrayList<Integer> res = new ArrayList<>();

        int row_start = 0, rowend = matrix.length - 1;
        int col_start = 0, colend = matrix[0].length - 1;

        for(int i = row_start; i <= rowend; i++) {
            if(i % 2 == 0) {
                for(int j = col_start; j <= colend; j++) {
                    res.add(matrix[i][j]);
                }
            }
            else {
                for(int j = colend; j >= col_start; j--) {
                    res.add(matrix[i][j]);
                }
            }
        }

        return res;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-matrix-in-snake-pattern-1587115621/1)