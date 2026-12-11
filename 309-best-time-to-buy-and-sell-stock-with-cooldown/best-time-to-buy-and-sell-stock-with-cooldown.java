class Solution {
    private int stockDfs(int[] prices , int idx , boolean buy, int[][] dp){

        if(idx>=prices.length || idx<0){
            return 0;
        }
        int profit = 0;
        if(dp[idx][buy? 1:0]!=-1){
            return dp[idx][buy? 1:0];
        }

        if(buy){
            int pick = -prices[idx] + stockDfs(prices,idx+1,false,dp);
            int notPick = stockDfs(prices,idx+1,true,dp);
            profit = Math.max(profit,Math.max(pick,notPick));
        }
        else{
            int pick = prices[idx] + stockDfs(prices, idx+2 ,true,dp);
            int notPick = stockDfs(prices , idx+1,false,dp);
            profit=Math.max(profit,Math.max(pick,notPick));
        }

        dp[idx][buy? 1:0]=profit;
        return  profit;
    }
    public int maxProfit(int[] prices) {
          
        int[][] dp = new int [prices.length][2];
        for(int[] in : dp){
            Arrays.fill(in, -1);
        }
        return stockDfs(prices , 0,true,dp);
    }
}