class Solution {
    public List<List<Integer>> generate(int numRows) {
        
        List<List<Integer>> l = new ArrayList<>();
        int ans = 1;
        for(int i=0;i<numRows;i++)
        {
            List<Integer> a = new ArrayList<>();
            ans = 1;
            a.add(ans);
            for(int j=1;j<=i;j++)
            {
                ans = ans*(i-j+1)/(j);
                a.add(ans);
            }
            l.add(a);
        }
        return l;
    }
}