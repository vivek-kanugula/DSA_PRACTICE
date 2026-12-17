class Solution {
    public List<List<Integer>> generate(int numRows) {
        
        List<List<Integer>> l = new ArrayList<>();
        for(int i=0;i<numRows;i++)
        {
            List<Integer> a = new ArrayList<>();
            int prev = 1;
            a.add(prev);
            for(int j=1;j<=i;j++)
            {
                prev = (prev)*(i-j+1)/j;
                a.add(prev);
            }
            l.add(a);
        }
        return l;
    }
}