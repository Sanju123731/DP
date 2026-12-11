class Solution {
    public int uniquePaths(int m, int n) {
        // row:0 to m-1 | col:0to n-1;
        int [][]dp=new int[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                dp[i][j]=-1;
            }
        }
        
        return paths(0,0,m,n,dp);
    }
    public int paths(int Srow,int Scol,int Erow,int Ecol,int [][]dp)
    {
        if(Srow>=Erow || Scol>=Ecol) return 0;
        if(Srow==Erow-1 && Scol==Ecol-1) return 1;
        if(dp[Srow][Scol]!=-1) return dp[Srow][Scol];
        int downWays=paths(Srow+1,Scol,Erow,Ecol,dp);
        int rightWays=paths(Srow,Scol+1,Erow,Ecol,dp);
         return dp[Srow][Scol]=downWays+rightWays;
    }
}