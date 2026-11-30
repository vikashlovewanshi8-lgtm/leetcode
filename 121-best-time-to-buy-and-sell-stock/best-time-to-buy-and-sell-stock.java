class Solution {
    public int maxProfit(int[] prices) {
        int low=0;  //buy
        int high=1;  //sell
        int maxProfit=0;
        while(high<prices.length){
            if(prices[low]<prices[high]){
             
             int profit=prices[high]-prices[low];

             maxProfit=Math.max(maxProfit,profit);
            }else{
                low=high;
            }
            high++;
        }
        return maxProfit;
    }
}