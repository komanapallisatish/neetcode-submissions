class Solution {
    public int findLucky(int[] arr) {
        int max=0;
        for(int i=0;i<arr.length;i++){
            max=Math.max(max,arr[i]);
        }
        int[] freq=new int[max+1];
        for(int i=0;i<arr.length;i++){
            freq[arr[i]]++;
        }
        for(int i=max;i>=1;i--){
            if(freq[i]==i){
                return i;
            }
        }
        return -1;
    }
}