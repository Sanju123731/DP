
class Solution {
//  Recursion 
// T-C. O(2^m+n)
    //  public int uniquePaths(int m, int n) {
    //     
    //      return paths(0,0,m,n);
    // }
    // public int paths(int Srow,int Scol,int Erow,int Ecol)
    // {
    //     if(Srow>=Erow || Scol>=Ecol) return 0;
    //     if(Srow==Erow-1 && Scol==Ecol-1) return 1;
      
    //     int downWays=paths(Srow+1,Scol,Erow,Ecol);
    //     int rightWays=paths(Srow,Scol+1,Erow,Ecol);
    //      return downWays+rightWays;
    // }


    // memoiasation 
    // t.C.-O(m*n) | s.c.-O(m*n)

    // public int uniquePaths(int m, int n) {
    //     // row:0 to m-1 | col:0to n-1;
    //     int [][]dp=new int[m][n];
    //     for(int i=0;i<m;i++)
    //     {
    //         for(int j=0;j<n;j++)
    //         {
    //             dp[i][j]=-1;
    //         }
    //     }
        
    //     return paths(0,0,m,n,dp);
    // }
    // public int paths(int Srow,int Scol,int Erow,int Ecol,int [][]dp)
    // {
    //     if(Srow>=Erow || Scol>=Ecol) return 0;
    //     if(Srow==Erow-1 && Scol==Ecol-1) return 1;
    //     if(dp[Srow][Scol]!=-1) return dp[Srow][Scol];
    //     int downWays=paths(Srow+1,Scol,Erow,Ecol,dp);
    //     int rightWays=paths(Srow,Scol+1,Erow,Ecol,dp);
    //      return dp[Srow][Scol]=downWays+rightWays;
    // }

    // tabulation
    //  T.C.-O(m*n) | S.C-O(m*n)
//     public int minPathSum(int[][] grid) {
//         int m=grid.length;
//         int n=grid[0].length;
//         int dp[][]=new int[m][n];
          
//         for(int i=0;i<m;i++)
//         {
//             for(int j=0;j<n;j++)
//             {
//                  if(i==0 && j==0) dp[i][j]=grid[i][j];
//                   else if(i==0 && j!=0) dp[i][j]=dp[i][j-1]+grid[i][j];
//                   else  if(i!=0 && j==0) dp[i][j]=dp[i-1][j]+grid[i][j];

//                    else  dp[i][j]=grid[i][j]+Math.min(dp[i][j-1],dp[i-1][j]);
//             }
//         }
//         return dp[m-1][n-1];
// }



//  space optimisation
 public int minPathSum(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        
          
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                 if(i==0 && j==0) continue;
                  else if(i==0 && j!=0) grid[i][j]=grid[i][j-1]+grid[i][j];
                  else  if(i!=0 && j==0)grid[i][j]=grid[i-1][j]+grid[i][j];

                   else grid[i][j]=grid[i][j]+Math.min(grid[i][j-1],grid[i-1][j]);
            }
        }
        return grid[m-1][n-1];
}

}