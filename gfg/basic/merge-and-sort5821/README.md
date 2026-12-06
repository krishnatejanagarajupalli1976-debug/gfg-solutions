# Merge and Sort

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given two arrays  **arr1[]** and  **arr2[]**, return the merged array in ascending order containing unique elements.

 **Examples:** 

```
Input: arr1[] = [11, 1, 8], arr2[] = [10, 11]
Output: [1, 8, 10, 11]
Explanation: The ouput array after merging both the arrays and removing duplicates is [1, 8, 10, 11]

```

```
Input: arr1[] = [7, 1, 5, 3, 9], arr2[]  = [8, 4, 3, 5, 2, 6]
Output: [1, 2, 3, 4, 5, 6, 7, 8, 9] 
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T16:15:09.764Z  

```java

class Solution {
    public ArrayList<Integer> mergeNsort(int[] arr1, int[] arr2) {
        ArrayList<Integer> res = new ArrayList<>();

        int tl = arr1.length + arr2.length;
        int[] barr = new int[tl];

        int count = 0;

        for(int i = 0; i < arr1.length; i++) {
            barr[i] = arr1[i];
            count++;
        }

        int j = count;

        for(int i = 0; i < arr2.length; i++) {
            barr[j] = arr2[i];
            j++;
        }

        int temp;

        for(int i = 0; i < tl; i++) {
            for(int k = 0; k < tl-i-1; k++) {
                if(barr[k+1] < barr[k]) {
                    temp = barr[k];
                    barr[k] = barr[k+1];
                    barr[k+1] = temp;
                }
            }
        }

        for(int i = 0; i < tl; i++) {
            if(i == 0 || barr[i-1] != barr[i]) {
                res.add(barr[i]);
            }
        }

        return res;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/merge-and-sort5821/1)