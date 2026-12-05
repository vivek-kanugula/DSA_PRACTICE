class Solution {
    public void sortColors(int[] nums) {
        
        int n = nums.length;
        int x = 0 , y = 0 , z = n-1;
        while(y <= z)
        {
            if(nums[y] == 0)
            {
                int t = nums[x];
                nums[x] = nums[y];
                nums[y] = t;
                x++;
                y++;
            }
            else if(nums[y] == 2)
            {
                int t = nums[y];
                nums[y] = nums[z];
                nums[z] = t;
                z--;
            }
            else
                y++;
        }
    }
}