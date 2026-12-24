// 7. Reverse Integer
// Solved
// Medium
// Topics
// premium lock icon
// Companies
// Given a signed 32-bit integer x, return x with its digits reversed. If reversing x causes the value to go outside the signed 32-bit integer range [-231, 231 - 1], then return 0.

// Assume the environment does not allow you to store 64-bit integers (signed or unsigned).

 

// Example 1:

// Input: x = 123
// Output: 321
// Example 2:

// Input: x = -123
// Output: -321
// Example 3:

// Input: x = 120
// Output: 21

class Solution {
    public int reverse(int x) {
        
        int reverses =0;
        while(x!=0){
            int digit = x%10; // extract the last number 
            if(reverses>Integer.MAX_VALUE/10 || reverses==Integer.MAX_VALUE/10 && digit>7)
            return 0;
            if(reverses<Integer.MIN_VALUE/10 || reverses ==Integer.MIN_VALUE/10 && digit<-8)
            return 0;
            reverses = reverses*10+digit;  // add the reverse number 
            x=x/10; // remove the last number after adding in the reverse;
        }

    return reverses;
    }
}