class Solution {
    public boolean isPerfectSquare(int num) {
        if(num>0){
            int sqr=(int)Math.sqrt(num);
            if(sqr*sqr==num){
                return true;
            }
            
        }
        return false;
    }
}