class Solution {
    public int uniquePathsWithObstacles(int[][] ob) {
        
        if(ob[0][0] == 1)
            return 0;
        int m = ob.length , n = ob[0].length;
        int[][] dp = new int[m][n];
        for(int[] r : dp)   
            Arrays.fill(r,-1);
        return path(m-1,n-1,ob,dp);
    }
    public int path(int m,int n,int[][] ob,int[][] dp)
    {
        if(m < 0 || n < 0)
            return 0;
        if(m == 0 && n == 0)
            return dp[0][0] = 1;
        if(ob[m][n] == 1)
            return 0;
        if(dp[m][n] != -1)
            return dp[m][n];
        int left = path(m,n-1,ob,dp);
        int up = path(m-1,n,ob,dp);
        return dp[m][n] = left+up;
    }
}