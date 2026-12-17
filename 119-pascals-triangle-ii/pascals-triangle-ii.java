class Solution {
    public List<Integer> getRow(int rowIndex) {
        
        List<Integer> l = new ArrayList<>();
        l.add(1);
        long prev = 1;
        for(int i=1;i<=rowIndex;i++)
        {
            prev = prev*(rowIndex-i+1)/i;
            l.add((int)prev);
        }
        return l;
    }
}