class Solution {

    public String encode(List<String> strs) {
        String s="";
        for(String i:strs){
            s+=i.length()+"#"+i;
        }
        return s;
    }

    public List<String> decode(String str) {
        List<String> lst= new ArrayList<>();
        int i=0,j=0,length=0;
        String s="";
        while(i<str.length()){
            j=i;
            while(str.charAt(j)!='#'){
                j++;
            }
            length=Integer.parseInt(str.substring(i,j));
            s=str.substring(j+1,j+1+length);
            i=j+1+length;
            lst.add(s);
        }
        return lst;
    }
}
