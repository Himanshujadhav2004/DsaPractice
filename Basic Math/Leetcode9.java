// 9. Palindrome Number
// Solved
// Easy
// Topics
// premium lock icon
// Companies
// Hint
// Given an integer x, return true if x is a palindrome, and false otherwise.

 

// Example 1:

// Input: x = 121
// Output: true
// Explanation: 121 reads as 121 from left to right and from right to left.
// Example 2:

// Input: x = -121
// Output: false
// Explanation: From left to right, it reads -121. From right to left, it becomes 121-. Therefore it is not a palindrome.
// Example 3:

// Input: x = 10
// Output: false
// Explanation: Reads 01 from right to left. Therefore it is not a palindrome.
class Solution {
    public boolean isPalindrome(int x) {
        int original =x;
        int reverse =0;
        if(x<0) return false;

        while(x!=0){
            int digit = x%10;// to get the last number
            reverse = reverse*10+digit; //to add the last number in the reverse number
            x=x/10; // remove the last number after adding the last number
        }
        return original==reverse;
    }
}