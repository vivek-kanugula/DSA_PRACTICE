class Solution {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        
        int n = nums.length , valid = -1 , invalid = -1, cnt = 0;
        for(int i=0;i<n;i++)
        {
            if(nums[i] > right)
                invalid = i;
            if(nums[i] >= left && nums[i] <= right)
                valid = i;
            if(valid > invalid)
                cnt += valid-invalid;
        }
        return cnt;
    }
}