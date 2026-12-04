class Solution {
    public int maxFrequency(int[] nums, int k) {
        
        Arrays.sort(nums);
        int n = nums.length , maxf = 1 , left = 0 , right = 0;
        long sum = 0;
        for(right=0;right<n;right++)
        {
            sum += nums[right];
            while(left <= right && (1L*nums[right]*1L*(right-left+1)-sum) > k)
            {
                sum-= nums[left];
                left++;
            }
            maxf = Math.max(maxf,right-left+1);
        }
        return maxf;
    }
}