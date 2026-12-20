class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first=strs[0];
        int min=first.length();
        for(int i=0;i<strs.length;i++){
           if(strs[i].length()<min) min=strs[i].length();
        }
        for(int i=0;i<min;i++){
            for(int j=1;j<strs.length;j++){
                if(first.charAt(i)!=strs[j].charAt(i)) return first.substring(0,i);
            }
        }
        return "gayu";
    }
}