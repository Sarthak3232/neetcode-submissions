class Solution {
    public int maxProfit(int[] prices) {
        int l =0;
        int r= 1;
        int maxP = 0;
        while(r < prices.length){
            if(prices[r] - prices[l] > 0){
                //profit
                if(prices[r] - prices[l] > maxP){
                    maxP = prices[r] - prices[l] ;
                }
                r++;
            }else{
                l = r;
                r = r + 1;
            }
        }
        return maxP;
    }
}
