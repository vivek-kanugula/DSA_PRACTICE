class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> l = new ArrayList<>();
        int n = nums.length;
        for(int i=0;i<n-3;i++)
        {
            if(i>0 && nums[i] == nums[i-1])
            continue;
            for(int j=i+1;j<n-2;j++)
            {
                if(j>i+1 && nums[j] == nums[j-1])
                continue;
                int k = j+1 , m = n-1;
                long rem = (long)(target)-nums[i]-nums[j];
                while(k<m)
                {
                   
                    if((long)(nums[k]+nums[m]) == rem)
                    {
                        List<Integer> al = Arrays.asList(nums[i],nums[j],nums[k],nums[m]);
                        l.add(al);
                        k++;
                        m--;
                        while(k<m && nums[k] == nums[k-1])
                        k++;
                        while(k<m && nums[m] == nums[m+1])
                        m--;
                    }
                    else if((long)(nums[k]+nums[m])<rem)
                    k++;
                    else
                    m--;
                }
            }
        }
        return l;
    }
}