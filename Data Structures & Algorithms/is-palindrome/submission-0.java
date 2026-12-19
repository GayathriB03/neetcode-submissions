class Solution {
    public boolean isPalindrome(String s) {
        
       s=s.replaceAll("[^a-zA-Z0-9]","");
       char[] arr = new char[s.length()];
       int index=0;
       for(int i=s.length()-1;i>=0;i--){
          arr[index++]=s.charAt(i);
       }
       String s2=new String(arr);
       System.out.print(s2);
       return s.equalsIgnoreCase(s2); 
    }
}
