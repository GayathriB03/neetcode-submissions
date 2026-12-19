class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       HashMap<Integer,Integer> map = new HashMap<>();
       for(int i : nums){
        map.put(i,map.getOrDefault(i,0)+1);
       }
       List<Integer>[] lst = new List[nums.length+1];
       for(Integer i:map.keySet()){
        int freq =map.get(i);
        if(lst[freq]==null){
            lst[freq]=new ArrayList();
        }
        lst[freq].add(i);
       }
       
       int arr[] = new int[k];
       int c=0;
       for(int i=lst.length-1;i>=0;i--){
        if(lst[i]!=null){
            for(int j:lst[i]){
               arr[c++]=j;
            }
            if(c==k) return arr;
        }
       }
       return arr;
    }
}
