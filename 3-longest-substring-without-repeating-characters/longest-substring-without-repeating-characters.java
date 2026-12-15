class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        HashMap<Character,Integer> hm = new HashMap<>();
        int i = 0 , j = 0 , max = 0;
        while(j < s.length())
        {
            if(hm.containsKey(s.charAt(j)) && hm.get(s.charAt(j)) >= i)
            {
                i = hm.get(s.charAt(j))+1;
            }
            hm.put(s.charAt(j),j);
            max = Math.max(max,j-i+1);
            j++;
        }
        return max;
    }
}