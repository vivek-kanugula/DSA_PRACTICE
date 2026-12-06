class Solution {
    public int longestConsecutive(int[] nums) {
        
        HashSet<Integer> hs = new HashSet<>();
        for(int i:nums)
            hs.add(i);
        int max = 0;
        for(int i : hs)
        {
            int cnt = 1;
            int x = i;
            if(x == Integer.MIN_VALUE || !hs.contains(x-1))
            {
                while(x!= Integer.MAX_VALUE && hs.contains(x+1))
                {
                    cnt++;
                    x++;
                }
                max = Math.max(max,cnt);
            }
        }
        return max;
    }
}