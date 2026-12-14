class Solution {
    public int maxScore(int[] cardPoints, int k) {
        
        int max = 0 , n = cardPoints.length , curr = 0;
        for(int i=0;i<k;i++)
        {
            curr += cardPoints[i];
        }
        max = curr;
        int i = k-1 , j = n-1;
        while(i >= 0)
        {
            curr-=cardPoints[i--];
            curr += cardPoints[j--];
            max = Math.max(max,curr);
        }
        return max;
    }
}