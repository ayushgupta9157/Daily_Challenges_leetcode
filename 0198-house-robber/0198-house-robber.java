class Solution {
    public int robber(int[] nums,int i,int[] dp){
        if (i >= nums.length) {
            return 0;
        }
        if(dp[i]!=-1) return dp[i];
        return dp[i]=Math.max(nums[i]+robber(nums,i+2,dp),robber(nums,i+1,dp));
    }
    public int rob(int[] nums) {
        if(nums.length==0) return 0;
        if(nums.length==1) return nums[0];
        if(nums.length==2) return Math.max(nums[0],nums[1]);
        int[] dp = new int[nums.length];
        Arrays.fill(dp,-1);
        return robber(nums,0,dp);
    }
}