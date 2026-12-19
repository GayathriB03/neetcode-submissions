class Solution {
    public int lengthOfLIS(int[] nums) {
       ArrayList<Integer> lst =  new ArrayList<Integer>();
       for(int i : nums){
        int left=0;
        int right=lst.size();
        while(left<right){
            int mid=left+(right-left)/2;
            if(lst.get(mid)<i) left=mid+1;
            else right=mid;
        }
        if(left==lst.size()) lst.add(i);
        else lst.set(left,i); 
       } 
       return lst.size();
    }
}
