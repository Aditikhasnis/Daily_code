class Solution {
        private int stockDfs(int[] prices,int k , int idx, int buy,int[][][] dp){
        if(idx>=prices.length || idx<0 || k<=0){
            return 0;
        }
        if(dp[idx][buy][k]!=-1){
            return dp[idx][buy][k];
        }
        int profit=0;
        if(buy==1){
            int pick = -prices[idx] + stockDfs(prices,k,idx+1,0,dp);
            int notPick = stockDfs(prices,k,idx+1,1,dp);
            profit=Math.max(profit,Math.max(pick,notPick));
        }
        else {
            int pick = prices[idx] + stockDfs(prices,k-1,idx+1,1,dp);
            int NotPick = stockDfs(prices,k,idx+1,0,dp);
            profit=Math.max(profit,Math.max(pick,NotPick));
        }
        dp[idx][buy][k]=profit;
        return profit;
    }
    public int maxProfit(int k, int[] prices) {
        int[][][] dp = new int[prices.length][2][k+1];
        for(int[][] in : dp){
           for(int[] inner : in){
            Arrays.fill(inner,-1);
           }
        }
        return stockDfs(prices,k,0,1,dp);
    }
}