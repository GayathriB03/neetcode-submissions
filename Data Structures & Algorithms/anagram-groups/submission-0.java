class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       HashMap<HashMap<Character,Integer>,List<String>> map=new HashMap<>();
       for(String i: strs){
        HashMap<Character,Integer> m=new HashMap<>();
        for(Character j : i.toCharArray()){
            m.put(j,m.getOrDefault(j,0)+1);
        }
        if(!map.containsKey(m)){
           map.put(m,new ArrayList());
        }
        map.get(m).add(i);
       }
       return new ArrayList<>(map.values());
    }
}
