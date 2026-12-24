class Solution {
    public int candy(int[] ratings) {
        
        int sum = 1 , n = ratings.length, i = 1, peak = 0 , down = 0;
        while(i < n)
        {
            while(i < n && ratings[i] == ratings[i-1])
            {
                sum++;
                i++;
            }
            peak = 1;
            while(i <n && ratings[i] > ratings[i-1])
            {
                peak++;
                sum += peak;
                i++;
            }
            down = 1;
            while(i < n && ratings[i] < ratings[i-1])
            {
                sum+= down;
                down++;
                i++;
            }

            if(down > peak)
                sum += down-peak;
        }
        return sum;
    }
}