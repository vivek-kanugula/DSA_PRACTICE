class Solution {
    public int trap(int[] height) {
        
        int n = height.length , lmax = height[0] , rmax = height[n-1], l = 0 , r = n-1, sum = 0;
        while(l < r)
        {
            if(height[l] < height[r])
            {
                if(height[l] < lmax)
                    sum += lmax - height[l];
                else
                    lmax = height[l];
                l++;
            }
            else
            {
                if(height[r] < rmax)
                    sum += rmax - height[r];
                else
                    rmax = height[r];
                r--;
            }
        }
        return sum;
    }
}