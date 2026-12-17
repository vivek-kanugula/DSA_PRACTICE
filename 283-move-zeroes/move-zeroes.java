class Solution {
    public void moveZeroes(int[] nums) {
        
        int i = 0 , j = 0, n = nums.length;
        while(i<n && nums[i]!=0)
        i++;
        for(j=i+1;j<n;j++){
            if(nums[j] != 0)
            {
                nums[i] = nums[j];
                nums[j] = 0;
                i++;
            }
        }
    }
}