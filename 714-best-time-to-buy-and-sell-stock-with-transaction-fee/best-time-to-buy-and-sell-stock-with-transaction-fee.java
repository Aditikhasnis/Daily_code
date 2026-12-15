class Solution {
        private int stockDfs(int[] prices , int fee , int idx,int buy,int[][] dp){

        if(idx>=prices.length || idx<0){
            return 0;
        }
        if(dp[idx][buy]!=-1){
            return dp[idx][buy];
        }
        int profit =0;
        if(buy==1){
            int pick = -prices[idx]+stockDfs(prices,fee,idx+1,0,dp);
            int notPick = stockDfs(prices,fee,idx+1,1,dp);
            profit=Math.max(profit,Math.max(pick,notPick));
        }
        else{
            int pick = prices[idx]+ stockDfs(prices,fee,idx+1,1,dp)-fee;
            int notPick = stockDfs(prices,fee,idx+1,0,dp);
            profit=Math.max(profit,Math.max(pick,notPick));
        }
        dp[idx][buy]=profit;
        return profit;
    }
    
    public int maxProfit(int[] prices, int fee) {
        int[][] dp = new int[prices.length][2];
        for(int[] in : dp){
            Arrays.fill(in,-1);
        }
        return stockDfs(prices, fee , 0,1,dp);
    }
}