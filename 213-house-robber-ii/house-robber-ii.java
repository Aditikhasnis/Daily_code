class Solution {
    private int rob(int[] nums , int idx,int[] dp){

        if(idx>=nums.length){
            return 0;
        }
        if(dp[idx]!=Integer.MIN_VALUE){
            return dp[idx];
        }
        for(int i=idx ;i<nums.length;i++){
                int pick = nums[i] + rob(nums,2+i,dp);
                int notPick = rob(nums,idx+1,dp);
                dp[idx]  = Math.max(dp[idx] , Math.max(notPick,pick));

        }
        return dp[idx];
    }
    public int rob(int[] nums) {
            if(nums.length==1){
            return nums[0];
        }
        int[] exclLast = Arrays.copyOfRange(nums, 0, nums.length - 1);
        int[] exclFirst = Arrays.copyOfRange(nums, 1, nums.length);
        int[] dp1 = new int[exclLast.length];
        int[] dp2 = new int[exclFirst.length];
        Arrays.fill(dp1,Integer.MIN_VALUE);
         Arrays.fill(dp2,Integer.MIN_VALUE);
        int ans = rob(exclLast, 0,dp1);
        int ans2 =rob(exclFirst, 0,dp2);
        return Math.max(ans,ans2);
    }
}