# Second Largest Digit in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an alphanumeric string `s`, return *the **second largest** numerical digit that appears in* `s` *, or* `-1` *if it does not exist*.

An **alphanumeric** string is a string consisting of lowercase English letters and digits.

 

Original
Java
 **Example 1:** 

```
Input: s = "dfa12321afd"
Output: 2
Explanation: The digits that appear in s are [1, 2, 3]. The second largest digit is 2.

```

 **Example 2:** 

```
Input: s = "abc1111"
Output: -1
Explanation: The digits that appear in s are [1]. There is no second largest digit. 

```

 

 **Constraints:** 

- `1 <= s.length <= 500`
- `s` consists of only lowercase English letters and digits.

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 42.6 MB  
**Submitted:** 2027-01-02T11:37:48.710Z  

```java
class Solution {
    public int secondHighest(String s) {
        char ch1='0';
        int k=0;
        for(int i=0;i<s.length();i++){
            if(ch1 < s.charAt(i)){
                if(s.charAt(i)>= '0' && s.charAt(i)<= '9'){
                    ch1=s.charAt(i);
                    k=i;
                }
            }
        }
        char ch2='0';
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                if (ch < ch1 && ch > ch2) {
                    ch2 = ch;
                }
            }
        }

        if (ch2 == '0') {
            return -1;
        }

        return ch2 - '0';
        }
    }

```

---

[View on LeetCode](https://leetcode.com/problems/second-largest-digit-in-a-string/)