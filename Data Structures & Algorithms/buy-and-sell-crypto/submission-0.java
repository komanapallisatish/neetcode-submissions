class Solution {
    public int maxProfit(int[] prices) {
      int maxlength=0;
      int minvalue=prices[0];
      for(int i=1;i<prices.length;i++){
        if(minvalue>prices[i]){
            minvalue=prices[i];
        }else if(prices[i]-minvalue>maxlength){
            maxlength=prices[i]-minvalue;
        }

      }  
      return maxlength;
    }
}
