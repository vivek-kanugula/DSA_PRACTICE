class Solution {
    public int uniquePaths(int m, int n) {
        
        int[][] dp = new int[m][n];
        for(int[] row : dp)
            Arrays.fill(row,-1);
        return path(m-1,n-1,dp);
    }
    public int path(int m,int n,int[][] dp)
    {
        if(m == 0 && n == 0)
            return dp[0][0] = 1;
        if(m < 0 || n < 0)
            return 0;
        if(dp[m][n] != -1)
            return dp[m][n];
        int left = path(m,n-1,dp);
        int up = path(m-1,n,dp);
        return dp[m][n] = left+up;
    }
}