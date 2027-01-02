class Solution {
    public boolean canPartition(int[] nums) {
        
        int total = 0, n = nums.length;
        for(int i=0;i<n;i++)
        {
            total += nums[i];
        }
        if(total % 2 != 0)
            return false;
        boolean[][] dp = new boolean[n][total/2+1];
        for(int i=0;i<n;i++)
            dp[i][0] = true;
        if(nums[0] <= total/2)
            dp[0][nums[0]] = true;
        for(int i=1;i<n;i++)
        {
            for(int j=1;j<=total/2;j++)
            {
                dp[i][j] = dp[i-1][j] || ((nums[i] <= j) ? dp[i-1][j-nums[i]] : false);
            }
        }
        return dp[n-1][total/2];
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