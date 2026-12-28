class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n=arr.length;
        int L[]=new int[n];
        int R[]=new int[n];

        Stack<int[]> st=new Stack<>();
        for(int i=0;i<n;i++)
        {
            int cnt=1;
            while(!st.isEmpty()&&st.peek()[0]>arr[i])
            {
                cnt+=st.peek()[1];
                st.pop();
            }

            st.push(new int[]{arr[i],cnt});
            L[i]=cnt;

        }
        while(!st.isEmpty())
        {
            st.pop();
        }

        for(int r=n-1;r>=0;r--)
        {
            int cnt=1;

            while(!st.isEmpty()&&st.peek()[0]>=arr[r])
            {
                cnt+=st.peek()[1];
                st.pop();
            }
            st.push(new int[]{arr[r],cnt});
            R[r]=cnt;
        }
        long sum=0;
        int mod=1000000007;
        for(int i=0;i<n;i++)
        {
            sum=(sum+(long)arr[i]*L[i]*R[i])%mod;
        }
        return (int)sum;
    }
}