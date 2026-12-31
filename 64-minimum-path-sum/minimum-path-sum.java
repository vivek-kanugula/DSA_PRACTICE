class Solution {
    public int minPathSum(int[][] grid) {
        
        int m = grid.length , n = grid[0].length;
        int[][] dp = new int[m][n];
        for(int[] r : dp)
            Arrays.fill(r,-1);
        return sum(m-1,n-1,grid,dp);
    }
    public int sum(int m,int n,int[][] grid,int[][] dp)
    {
        if(m == 0 && n == 0)
            return dp[0][0] = grid[0][0];
        if(m < 0 || n < 0)
            return Integer.MAX_VALUE;
        if(dp[m][n] != -1)
            return dp[m][n];
        int left = sum(m,n-1,grid,dp);
        int up = sum(m-1,n,grid,dp);
        return dp[m][n] = grid[m][n]+Math.min(left,up);
    }
}