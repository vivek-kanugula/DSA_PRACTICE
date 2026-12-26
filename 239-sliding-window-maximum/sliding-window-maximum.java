class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        int n = nums.length, ind = 0;
        int[] res = new int[n-k+1];
        for(int i=0;i<n;i++)
        {
            while(!ad.isEmpty() && ad.peekFirst() <= i-k)
                ad.pollFirst();
            while(!ad.isEmpty() && nums[ad.peekLast()] <= nums[i])
                ad.pollLast();
            ad.offerLast(i);
            if(i >= k-1)
                res[ind++] = nums[ad.peekFirst()];
        }
        return res;
    }
}