class Solution {
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int count=0;
        boolean isVis[][]=new boolean[m][n];
        for(int i=0;i<m;i++)
        {
           for(int j=0;j<n;j++)
           {
            if(grid[i][j]=='1'  && isVis[i][j]==false)
            {
                bfs(i,j,grid,isVis);
                count++;
            }
           }
       }
       return count;

    }
    public class pair{
        int row;
        int col;
        pair(int row,int col)
        {
            this.row=row;
            this.col=col;
        }
    }
    public void bfs(int i,int j,char[][]grid,boolean isVis[][])
    {
        int m=grid.length;
        int n=grid[0].length;
        Queue<pair> q=new LinkedList<>();
        q.add(new pair(i,j));
        while(q.size()>0)
        {
            pair front=q.remove();
            int row=front.row;
            int col=front.col;

            //  top :row-1,col
            if(row>0)
     {
        if(isVis[row-1][col]==false && grid[row-1][col]=='1')
        {
            q.add(new pair(row-1,col));
            isVis[row-1][col]=true;
        }
     }
    //   bottom :row+1,col
            if(row+1<m)
     {
        if(isVis[row+1][col]==false && grid[row+1][col]=='1')
        {
            q.add(new pair(row+1,col));
            isVis[row+1][col]=true;
        }
     }

        

        // left  : row,col-1
          if(col>0)
     {
        if(isVis[row][col-1]==false && grid[row][col-1]=='1')
        {
            q.add(new pair(row,col-1));
            isVis[row][col-1]=true;
        }
     }
    //   right : row,col+1
          if(col+1<n)
     {
        if(isVis[row][col+1]==false && grid[row][col+1]=='1')
        {
            q.add(new pair(row,col+1));
            isVis[row][col+1]=true;
        }
     }

    }
}
}