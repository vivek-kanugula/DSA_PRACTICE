class Solution {
    public int countPrimes(int n) {
        
        if(n <= 2)
            return 0;
            int cnt = 0;
        boolean[] primes = new boolean[n];
        Arrays.fill(primes,true);
        primes[0] = false;
        primes[1] = false;
        for(int i=2;i*i < n;i++)
        {
            if(primes[i])
            {
                for(int j=i*i;j<n;j+=i)
                {
                    primes[j] = false;
                }
            }
        }
        for(boolean x : primes)
            {
                if(x)
                    cnt++;
            }
        return cnt;
    }
}