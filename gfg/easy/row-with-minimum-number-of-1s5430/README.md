# Row with Minimum 1s

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a 2D binary matrix(1-based indexed) **mat[][]**, find the row that contains the minimum number of 1's. If two or more rows contain the minimum number of 1's, the answer is the lowest of those indices.

 **Examples :** 

```
Input: mat[][] = [[1, 1, 1, 1], [1, 1, 0, 0], [0, 0, 1, 1], [1, 1, 1, 1]]
Output: 2
Explanation: Rows 2 and 3 contain the minimum number of 1's (2 each). Since, row 2 is less than row 3. Thus, the answer is 2.
``` ```
Input: mat[][] = [[0, 0, 0], [0, 0, 0], [0, 0, 0]]
Output: 1
Explanation: All the rows contain the same number of 1's (0 each). Among them, index 1 is the smallest, so the answer is 1.
```

## Solution

**Language:** Java  
**Runtime:** 0.94 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T17:42:09.438Z  

```java

class Solution {
    int minRow(int mat[][]) {
        int n = mat.length - 1;
        int m = mat[0].length - 1;

        int min_ones = Integer.MAX_VALUE;
        int ans = 1;

        for(int i = 0; i <= n; i++) {
            int count = 0;

            for(int j = 0; j <= m; j++) {
                if(mat[i][j] == 1) {
                    count++;
                }
            }

            if(count < min_ones) {
                min_ones = count;
                ans = i + 1;
            }
        }

        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/row-with-minimum-number-of-1s5430/1)