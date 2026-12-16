class Solution {
    public String minWindow(String s, String t) {
        
        int i = 0 , j = 0 , cnt = 0,  m = s.length() , n = t.length(), start = -1 , min = Integer.MAX_VALUE;
        int[] ft = new int[128];
        for(i=0;i<n;i++)
        {
            if(ft[t.charAt(i)] == 0)
                cnt++;
            ft[t.charAt(i)]++;
        }
        i=0;
        while(j < m){

            ft[s.charAt(j)]--;
            if(ft[s.charAt(j)] == 0)
                cnt--;
            while(i<=j && cnt == 0)
            {
                if(min > (j-i+1))
                {
                    min = j-i+1;
                    start = i;
                }
                ft[s.charAt(i)]++;
                if(ft[s.charAt(i)] > 0)
                    cnt++;
                i++;
            }
            j++;
        }
        return start == -1 ? "" : s.substring(start,start+min);
    }
}