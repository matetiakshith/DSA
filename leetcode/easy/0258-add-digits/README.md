# Add Digits

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `num`, repeatedly add all its digits until the result has only one digit, and return it.

 

Original
Java
 **Example 1:** 

```
Input: num = 38
Output: 2
Explanation: The process is
38 --> 3 + 8 --> 11
11 --> 1 + 1 --> 2 
Since 2 has only one digit, return it.

```

 **Example 2:** 

```
Input: num = 0
Output: 0

```

 

 **Constraints:** 

- `0 <= num <= 231 - 1`

 

 **Follow up:** Could you do it without any loop/recursion in `O(1)` runtime?

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 63.99%)  
**Memory:** 42.3 MB (beats 27.43%)  
**Submitted:** 2026-12-24T10:52:32.484Z  

```java
class Solution {
     static int findSum(int sum,int num){
        int k=0;
        while(num != 0){
            k=num%10;
            sum+=k;
            num/=10;
        }
        return sum;
    }
    
    public static int addDigits(int num) {
        if(num>=0 && num<=9)
            return num;
        int sum=0;
        while(num >= 10){
            sum=findSum(0,num);
            num=sum;
        }
        return sum;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/add-digits/)