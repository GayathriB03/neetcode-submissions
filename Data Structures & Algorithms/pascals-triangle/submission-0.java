class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> lst = new ArrayList<>();
        for(int i=0;i<numRows;i++){
            int c=1;
            List <Integer> newlst = new ArrayList<>();
            for(int j=0;j<=i;j++){
                newlst.add(c);
                c=c*(i-j)/(j+1);
 
            }
            lst.add(newlst);
        }
        return lst;
    }
}