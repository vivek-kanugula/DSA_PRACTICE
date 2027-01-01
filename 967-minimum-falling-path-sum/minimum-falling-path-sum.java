class Solution {
    public int minFallingPathSum(int[][] matrix) {
        
        int n = matrix.length;
        int min = 1000000000;
        int[][] dp = new int[n][n];
        for(int i=0;i<n;i++)
        {
            dp[0][i] = matrix[0][i];
        }

        for(int i=1;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                int left = j > 0 ? dp[i-1][j-1] : 1000000000;
                int right = j < n-1 ? dp[i-1][j+1] : 1000000000;
                int up = dp[i-1][j];
                dp[i][j] = matrix[i][j] + Math.min(up,Math.min(left,right));
            }
            
        }
        for(int i=0;i<n;i++)
        {
            min = Math.min(min,dp[n-1][i]);
        }
        return min;
    }
    public int sum(int m,int n,int[][] mat,int[][] dp)
    {
        if(n < 0 || n > mat.length-1)
            return 1000000000;
        if(m == 0)
            return mat[m][n];
        if(dp[m][n] != 1000000000)
            return dp[m][n];
        int up = 0 , left = 0 , right = 0;
        up = sum(m-1,n,mat,dp);
        left = sum(m-1,n-1,mat,dp);
        right = sum(m-1,n+1,mat,dp);
        return dp[m][n] = mat[m][n]+Math.min(left,Math.min(right,up));
    }
}