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