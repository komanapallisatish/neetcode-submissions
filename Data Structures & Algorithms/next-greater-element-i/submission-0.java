class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            ans[i]=-1;
            int j=0;
            while(j<nums1.length &&
                nums2[j]!=nums1[i]){
                 j++;
            }
            int k=j+1;
            while(k<nums2.length){
                if(nums2[k]>nums1[i]){
                    ans[i]=nums2[k];
                    break;
                }
                k++;
            }
        }
        return ans;
    }
}