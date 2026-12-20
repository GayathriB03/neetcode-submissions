/*class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first=strs[0];
        for(int i=0;i<first.length();i++){
            for(int j=1;j<strs.length;j++){
                if(first.charAt(i)!=strs[j].charAt(i) || i>=strs[j].length()){
                    return first.substring(0,i);
                }
            }
        }
        return first;
    }
}*/

class Solution {
    public String longestCommonPrefix(String[] strs) {

        // Reference string
        String first = strs[0];

        // Select each character
        for(int i = 0; i < first.length(); i++){

            // Compare with every remaining string
            for(int j = 1; j < strs.length; j++){

                // Check length and character mismatch
                if(i >= strs[j].length() ||
                   first.charAt(i) != strs[j].charAt(i)){

                    // Return previously matched characters
                    return first.substring(0, i);
                }
            }
        }

        // Entire first string matches
        return first;
    }
}