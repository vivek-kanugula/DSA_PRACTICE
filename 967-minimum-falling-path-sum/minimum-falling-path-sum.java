class Solution {
    public int minFallingPathSum(int[][] matrix) {
        
        int n = matrix.length;
        int min = 1000000000;
        
        int[][] dp = new int[n][n];
        for(int[] r : dp)
            Arrays.fill(r,1000000000);
        for(int i=0;i<n;i++)
        {
            min = Math.min(min,sum(n-1,i,matrix,dp));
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