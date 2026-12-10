class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        int n = nums.length , m = operations.length;
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            hm.put(nums[i],i);
        }

        for(int i=0;i<m;i++)
        {
            hm.put(operations[i][1],hm.get(operations[i][0]));
            hm.remove(operations[i][0]);
        }

        for(Map.Entry<Integer,Integer> e : hm.entrySet())
        {
            nums[e.getValue()] = e.getKey();
        }
        return nums;
    }
}