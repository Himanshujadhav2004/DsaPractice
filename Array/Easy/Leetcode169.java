
// 169. Majority Element
// Example 1:

// Input: nums = [3,2,3]
// Output: 3
// Example 2:

// Input: nums = [2,2,1,1,1,2,2]
// Output: 2

class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
int n = nums.length;
for(int num : nums){
    map.put(num,map.getOrDefault(num,0)+1);
    

    if(map.get(num)>n/2)return num;
    }
    return -1;
    }
}

// optimal solution
class Solution {
    public int majorityElement(int[] nums) {
        
        int el =0;
        int count= 0;

        for(int num:nums){

            if(count==0){
                el=num;
            }

            if(el==num){
                count++;
            }
            else{
                count--;
            }
        }
        return el;
    }
}