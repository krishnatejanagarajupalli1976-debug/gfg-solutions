# Make Distinct Digit Array

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]**  of non-negative integers, find all distinct digits present in the array elements. Return the digits in ascending order.

 **Examples :** 

```
Input: arr[] = [131, 11, 48]
Output: [1, 3, 4, 8]
Explanation: 1, 3, 4, and 8 are only distinct digits that can be extracted from the numbers of the array.

```

```
Input: arr[] = [111, 222, 333, 4444, 666]
Output: [1, 2, 3, 4, 6]
Explanation: 1, 2, 3, 4, and 6 are only distinct digits that can be extracted from the numbers of the array.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T17:09:24.164Z  

```java
class Solution {
    public ArrayList<Integer> distDigit(int[] arr) {
        // code here
        boolean[] visited=new boolean[10];
        int digit=0;
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==0) visited[0]=true;
            while(arr[i]>0)
            {
                digit=arr[i]%10;
                arr[i]=arr[i]/10;
                visited[digit]=true;
                
            }
        }
        for(int i=0;i<10;i++)
        {
            if(visited[i])
            res.add(i);
        }
        return res;
        
        
    }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/make-a-distinct-digit-array2007/1)