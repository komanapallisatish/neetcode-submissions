class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int maxlength=0;
        int i=0;
        for(int j=0;j<s.length();j++){
            for(int k=i;k<j;k++){
                if(s.charAt(j)==s.charAt(k)){
                    i=k+1;
                    break;
                }
            }
            int length=j-i+1;
            if(length>maxlength){
                maxlength=length;
            }
            

        }
        return maxlength;
    }
}
