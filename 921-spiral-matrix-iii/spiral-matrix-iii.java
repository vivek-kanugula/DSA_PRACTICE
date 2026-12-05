class Solution {
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        
        int[][] result = new int[rows*cols][2];
        int  n = rows*cols , ind = 0 , k = 1 , steps = 1;
        int[][] dir = {{0,1},{1,0},{0,-1},{-1,0}};
        result[0][0] = rStart;
        result[0][1] = cStart;
        while(k < n)
        {
        for(int time = 0;time<2;time++)
         {
            
            for(int i = 0;i<steps;i++)
            {
                rStart = rStart + dir[ind%4][0];
            cStart = cStart + dir[ind%4][1];
            if(rStart >= 0 && rStart < rows && cStart >=0 && cStart < cols)
            {
                result[k][0] = rStart;
                result[k][1] = cStart;
                k++;
            }
            }

            ind++;
         }
            steps++;
         }
        return result;
    }
}