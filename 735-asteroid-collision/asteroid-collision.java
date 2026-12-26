class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        
        int n = asteroids.length;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++)
        {
            if(asteroids[i] > 0)
            {
                st.push(asteroids[i]);
            }
            else
            {
                while(!st.isEmpty() && st.peek() > 0 && st.peek() < Math.abs(asteroids[i]))
                {
                    st.pop();
                }

                if(st.isEmpty())
                {
                    st.push(asteroids[i]);
                    continue;
                }
                else{

                    if(st.peek() > 0 && st.peek() >= Math.abs(asteroids[i]))
                    {
                        if(st.peek()  == Math.abs(asteroids[i]))
                            st.pop();
                        continue;
                    }
                    else if(st.peek() < 0)
                    {
                        st.push(asteroids[i]);
                        continue;
                    }

                }
            }
        }

        int[] res = new int[st.size()];
        for(int i=res.length-1;i>=0;i--)
        {
            res[i] = st.pop();
        }
        return res;
    }
}