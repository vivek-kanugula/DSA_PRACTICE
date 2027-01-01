class Solution {
    public int cherryPickup(int[][] grid) {
        
        int m = grid.length , n = grid[0].length;
        int[][][] dp = new int[m][n][n];
        for(int j1=0;j1<n;j1++)
        {
            for(int j2=0;j2<n;j2++)
            {
                if(j1 == j2)
                    dp[m-1][j1][j2] = grid[m-1][j1];
                else
                    dp[m-1][j1][j2] = grid[m-1][j1] + grid[m-1][j2];
            }
        }

        for(int i=m-2;i>=0;i--)
        {
            for(int j1=0;j1<n;j1++)
            {
                for(int j2=0;j2<n;j2++)
                {
                    for(int d1 = -1;d1 <= 1;d1++)
        {
            for(int d2 = -1;d2<= 1;d2++)
            {
                int val = 0;
                if(j1 == j2)
                    val = grid[i][j1];
                else
                    val = grid[i][j1]+grid[i][j2];
                if(j1+d1 >= 0 && j2+d2 >=0 && j1+d1 < n && j2+d2 < n)
                val += dp[i+1][j1+d1][j2+d2];
                dp[i][j1][j2] = Math.max(dp[i][j1][j2],val);
            }
        }
                }
            }
        }
        return dp[0][0][n-1];
    }
    public int sum(int i,int j1,int j2,int[][] grid,int m,int n,int[][][] dp)
    {
        if(j1 < 0 || j2 < 0 || j1 > n-1 || j2 > n-1)
            return -100000000;
        if(i == m-1)
        {
            if(j1 == j2)
            {
                return grid[i][j1];
            }
            else
            {
                return grid[i][j1]+grid[i][j2];
            }
        }
        if(dp[i][j1][j2] != -100000000)
            return dp[i][j1][j2];
        int max = 0;
        for(int d1 = -1;d1 <= 1;d1++)
        {
            for(int d2 = -1;d2<= 1;d2++)
            {
                int val = 0;
                if(j1 == j2)
                    val = grid[i][j1];
                else
                    val = grid[i][j1]+grid[i][j2];
                val += sum(i+1,j1+d1,j2+d2,grid,m,n,dp);
                max = Math.max(max,val);
            }
        }
        return dp[i][j1][j2] = max;
    }
}