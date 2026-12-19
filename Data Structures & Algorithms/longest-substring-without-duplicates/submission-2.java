class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max=0;
        ArrayList<Character> arr= new ArrayList<>();
        for(int j=0;j<s.length();j++){
            while(arr.contains(s.charAt(j))){
                arr.remove(0);
                
           
            }
            arr.add(s.charAt(j));
            max=Math.max(max,arr.size());
        }
        return max;
    }
}
