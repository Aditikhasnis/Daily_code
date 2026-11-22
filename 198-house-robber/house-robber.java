class Solution {
    private int dfs(int[] nums , int i ,int[] dp){
        if(i>=nums.length){
            return 0;
        }
        if(i+2<dp.length && dp[i]!=-1){
            return dp[i];
        }
        int pick = nums[i] + dfs(nums , i+2,dp);
        int notPick = dfs(nums , i+1,dp);
        dp[i]=Math.max(pick,notPick);
        return dp[i];
    }
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp,-1);
        return dfs(nums,0,dp);
    }
}