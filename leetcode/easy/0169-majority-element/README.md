# Majority Element

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `nums` of size `n`, return *the majority element*.

The majority element is the element that appears more than `⌊n / 2⌋` times. You may assume that the majority element always exists in the array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,2,3]
Output: 3

```

 **Example 2:** 

```
Input: nums = [2,2,1,1,1,2,2]
Output: 2

```

 

 **Constraints:** 

- `n == nums.length`
- `1 <= n <= 5 * 104`
- `-109 <= nums[i] <= 109`
- The input is generated such that a majority element will exist in the array.

 

 **Follow-up:** Could you solve the problem in linear time and in `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 25 ms (beats 5.53%)  
**Memory:** 57.1 MB (beats 71.20%)  
**Submitted:** 2026-12-23T13:38:10.969Z  

```java
class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> fr=new HashMap<>();
        int max=0, major=0;
        for(int i=0;i<nums.length;i++){
            fr.put(nums[i],fr.getOrDefault(nums[i],0)+1);
            if(max < fr.get(nums[i])){
                max=fr.get(nums[i]);
                major=nums[i];
            }
        }
        return major;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/majority-element/)