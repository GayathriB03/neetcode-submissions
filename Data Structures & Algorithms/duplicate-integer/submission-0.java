
class Solution {
    public boolean hasDuplicate(int[] nums) {
       Arrays.sort(nums); 
       int left=0;
       int right=1;
       while(left<nums.length-1 && right<nums.length){
        if(nums[left]==nums[right]){
            return true;
        }
        left++;
        right++; 

       }
       return false;
    }
}