class Solution {
    public String reverseWords(String s) {
     String[] arr=s.split(" ");
     StringBuilder result=new StringBuilder();
     for(int i=0;i<arr.length;i++){
        StringBuilder word=new StringBuilder(arr[i]);
        result.append(word.reverse());
        if(i<arr.length-1){
            result.append(" ");
        }
     }
     return result.toString();
    }
}
