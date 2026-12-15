class Solution {
    public int characterReplacement(String s, int k) {
        
        int i = 0 , j = 0 , maxf = 0 , n = s.length(), max = 0;
        int[] f = new int[26];
        while(j < n)
        {
            f[s.charAt(j)-'A']++;
            maxf = Math.max(maxf,f[s.charAt(j)-'A']);
            while((j-i+1-maxf) > k)
            {
                f[s.charAt(i)-'A']--;
                maxf = Math.max(maxf,f[s.charAt(i)-'A']);
                i++;
            }
            max = Math.max(max,j-i+1);
            j++;
        }
        return max;
    }
}