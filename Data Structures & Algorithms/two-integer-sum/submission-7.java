class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> m= new HashMap<>();
        int comp=0;
        for(int i=0;i<nums.length;i++){
           comp=target-nums[i];
           if(m.containsKey(comp)){
            return new int[]{m.get(comp),i};
           }
           else m.put(nums[i],i);
        }
        return new int[]{};
    }   
}
