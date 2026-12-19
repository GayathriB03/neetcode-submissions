class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0;
        int max=0;
        ArrayList<Character> arr= new ArrayList<>();
        for(int j=0;j<s.length();j++){
            while(arr.contains(s.charAt(j)) && i<=j){
                arr.remove(0);
                i++;
           
            }
            arr.add(s.charAt(j));
            max=Math.max(max,arr.size());
        }
        return max;
    }
}
