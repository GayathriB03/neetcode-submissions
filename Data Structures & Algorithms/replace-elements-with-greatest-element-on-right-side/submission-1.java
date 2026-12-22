class Solution {
    public int[] replaceElements(int[] arr) {
        int max=arr[arr.length-1];
        for(int i=arr.length-1;i>=0;i--){
            int val=arr[i];
            arr[i]=max;
            if(val>max) max=val;
        }
        arr[arr.length-1]=-1;
        return arr;
    }
}