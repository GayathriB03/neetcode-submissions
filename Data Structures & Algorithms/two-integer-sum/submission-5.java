class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> m= new HashMap<>();
        int comp=0;
        int[] arr=new int[2];
        for(int i=0;i<nums.length;i++){
           comp=target-nums[i];
           if(m.containsKey(comp)){
            arr[0]=m.get(comp);
            arr[1]=i;
           }
           else m.put(nums[i],i);
        }
        return arr;
    }   
}
