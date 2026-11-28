class Solution {
    int cheap=0;
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;
        int copies[]=new int[n];
        cheap=Integer.MAX_VALUE;

        int dp[][]=new int[1001][1501];

        for(int rows[]:dp)
        {
            Arrays.fill(rows,-1);
        }
        for(int i=0;i<n;i++)
        {
            cheap=Math.min(cheap,items[i][1]);
            int c=0;
            for(int j=0;j<n;j++)
            {
                if(i==j)
                    continue;
                if(items[j][0]%items[i][0]==0)
                    c++;
            }
            copies[i]=c;
        }
        

        return copy(n,items,budget,copies,dp);

    }
    
    public int copy(int n, int[][] items, int budget, int[] copies,int[][] dp)
    {
        if(n==0)
            return budget/cheap;

        if(dp[n-1][budget]!=-1)
            return dp[n-1][budget];
        int take=0;
        int skip=0;

        if(budget>=items[n-1][1])
        {
            take=1+copies[n-1]+copy(n-1,items,budget-items[n-1][1],copies,dp);
        }

        skip=copy(n-1,items,budget,copies,dp);
        
        return dp[n-1][budget]=Math.max(take, skip);
    }
}