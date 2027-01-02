class Solution {
    public boolean canPartition(int[] nums) {
        
        int total = 0, n = nums.length;
        for(int i=0;i<n;i++)
        {
            total += nums[i];
        }
        if(total % 2 != 0)
            return false;
        Boolean[][] dp = new Boolean[n][total/2+1];
        return sum(n-1,nums,total/2,dp);
    }
    public boolean sum(int ind,int[] nums,int t,Boolean[][] dp)
    {
        if(t < 0)
            return false;
        if(t == 0)
            return true;
        if(ind == 0)
            return nums[ind] == t;
        if(dp[ind][t] != null)
            return dp[ind][t];
        return dp[ind][t] = sum(ind-1,nums,t-nums[ind],dp) || sum(ind-1,nums,t,dp);
    }
}