class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        
        return atmost(nums,k)-atmost(nums,k-1);
    }
    public int atmost(int[] nums,int k)
    {
        if(k<0)
            return 0;
        int i = 0 , j = 0 , sum = 0, cnt = 0;
        while(j < nums.length)
        {
            sum += nums[j]%2;
            while(i <= j && sum > k)
            {
                sum -= nums[i]%2;
                i++;
            }
            cnt += j-i+1;
            j++;
        }
        return cnt;
    }
}