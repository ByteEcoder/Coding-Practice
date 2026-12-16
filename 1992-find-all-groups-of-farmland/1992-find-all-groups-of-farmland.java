class Solution {
    int n,m,r2,c2;
    
    public int[][] findFarmland(int[][] land) {
        n=land.length;
        m=land[0].length;
    ArrayList<int[]> res=new ArrayList<>();
    boolean visited[][] =new boolean[n][m];
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<m;j++)
        {
            if(land[i][j]==1 && !visited[i][j])
            {
                r2=-1;
                c2=-1;

                dfs(land,visited,i,j);
                res.add(new int[]{i,j,r2,c2});
            }
        }
    }
    return res.toArray(new int[res.size()][]);
    }
    public void dfs(int[][] land, boolean visited[][],int i, int j)
    {
          
        if(i<0||i>=n||j<0||j>=m||land[i][j]==0||visited[i][j])
            return;
        visited[i][j]=true;
        r2 = Math.max(r2, i);
        c2 = Math.max(c2, j);
        dfs(land,visited,i+1,j);
        dfs(land,visited,i,j+1);
        dfs(land,visited,i-1,j);
        dfs(land,visited,i,j-1);
        

    }
}