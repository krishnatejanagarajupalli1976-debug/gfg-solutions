# Middle Swap in 4x4 Grid

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a 4 x 4 matrix **mat[][]**  containing integers. Modify this matrix by swapping its middle rows and middle columns. Specifically:

- Swap the 2nd row with the 3rd row.
- Swap the 2nd column with the 3rd column.

 **Examples:** 

```
Input: mat[][] = [[1, 2, 3, 4], [0, 1, 0, 0], [0, 0, 1, 0], [0, 0, 0, 1]]
Output: [[1, 3, 2, 4], [0, 1, 0, 0], [0, 0, 1, 0], [0, 0, 0, 1]]
Explanation: Swap the 2nd and 3rd row. then Swap the 2nd and 3rd column.
``` ```
Input: mat[][] = [[0, 1, 4, 4], [12, 5, 14, 12], [20, 20, 21, 20], [1, 6, 8, 9]]
Output: [[0, 4, 1, 4], [20, 21, 20, 20], [12, 14, 5, 12], [1, 8, 6, 9]]
Explanation: Swap the 2nd and 3rd row. then Swap the 2nd and 3rd column.
```

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T16:45:02.480Z  

```java
class Solution {
    public void middleSwap(int[][] mat) {
        // code here
        int m=mat.length;
        int n=mat[0].length;
        //row swap
            int[] temp=mat[1];
            mat[1]=mat[2];
            mat[2]=temp;
        //column swap
        for(int i=0;i<4;i++)
        {
            int temp1=mat[i][1];
            mat[i][1]=mat[i][2];
            mat[i][2]=temp1;
        }
        
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/middle-swap/1)