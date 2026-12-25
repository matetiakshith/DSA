# Q1. Longest Subsequence With Prime Differences I

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums`.

A **subsequence** of `nums` is called **good** if the difference between the **indices** of every pair of **adjacent** elements in the subsequence is a **prime number**.

In other words, if a subsequence is `[nums[i1], nums[i2],..., nums[ik]]`, where `i1 < i2 <... < ik`, then `ij - ij-1` must be prime for every `2 <= j <= k`.

A subsequence consisting of a single element is always considered good.

Return the length of the **longest good subsequence** of `nums`.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [5,20,11]

 **Output:** 2

 **Explanation:** 

- One of the longest good subsequences of `nums` is `[5, 11]`.
- The selected elements are at indices 0 and 2.
- The difference between their indices is `2 - 0 = 2`, which is prime.
- Thus, the answer is 2.

 **Example 2:** 

 **Input:** nums = [12,5,10,13,15,6]

 **Output:** 3

 **Explanation:** 

- One of the longest good subsequences of `nums` is `[12, 13, 6]`.
- The selected elements are at indices 0, 3, and 5.
- The differences between adjacent indices are `3 - 0 = 3` and `5 - 3 = 2`, both of which are prime.
- Thus, the answer is 3.

 

 **Constraints:** 

- `2 <= nums.length <= 100`
- `1 <= nums[i] <= 100`

## Solution

**Language:** Java  
**Runtime:** 58 ms (beats 5.98%)  
**Memory:** 45.7 MB (beats 96.70%)  
**Submitted:** 2026-12-25T17:19:24.214Z  

```java
class Solution {
    boolean isPrime(int k){
        if (k <= 1) return false;
        int count=0;
        for(int i=2;i<=k/2;i++){
            if(k%i == 0){
                count++;
            }
        }
        return count==0;
    }
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        int max=1;
        for(int i=0;i<n;i++){
            dp[i]=1;
            for(int j=0;j<i;j++){
                if(isPrime(i-j)){
                    dp[i]=Math.max(dp[i],dp[j]+1);
                }
            }
            max=Math.max(max,dp[i]);
        }
        return max;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-subsequence-with-prime-differences-i/)