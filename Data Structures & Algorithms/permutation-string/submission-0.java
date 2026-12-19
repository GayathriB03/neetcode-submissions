class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character,Integer> m1 = new HashMap<>();
        HashMap<Character,Integer> m2 = new HashMap<>();
        for(char i : s1.toCharArray()){
            m1.put(i,m1.getOrDefault(i,0)+1);
        }
        int i=0;

        for(int j=0;j<s2.length();j++){
            m2.put(s2.charAt(j),m2.getOrDefault(s2.charAt(j),0)+1);
            if(j-i+1>s1.length()){
                m2.put(s2.charAt(i),m2.get(s2.charAt(i))-1);
                if(m2.get(s2.charAt(i))==0) m2.remove(s2.charAt(i));
                i++;
            }
            if(m1.equals(m2)) return true;
        }
        return false;
        
    }
}
