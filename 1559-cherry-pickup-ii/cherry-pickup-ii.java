class Solution {
    private  final int[][]  dir  = new int[][]{ new int[]{1,-1} , new int[]{1,0}, new int[]{1,1}};
    private boolean checkBoundary(int row1, int col1 , int col2 , int[][] grid){
        if(row1>=grid.length || row1<0 || col1>=grid[0].length || col1<0 || col2>=grid[0].length || col2<0){
            return true;
        }
        return false;
    }
    private int cherryPickUpDfs(int[][] grid , int row , int col1 , int col2 , int[][][] dp ){
              if(checkBoundary(row,col1,col2 ,grid)){
            return Integer.MIN_VALUE;
        }

        if(dp[row][col1][col2]!=-1){
            return dp[row][col1][col2];
        }
        int maxi = Integer.MIN_VALUE;

        int cherries = grid[row][col1];
        if(col1!=col2){
            cherries+=grid[row][col2];
        }
        if(row==grid.length-1){
            return cherries;
        }
        for(int i=0;i<dir.length;i++)
        {
            int newCol1 = col1+ dir[i][1];
            for(int j=0;j<dir.length;j++){
                int newCol2 = col2 + dir[j][1];
                int cost = cherryPickUpDfs(grid,row+1,newCol1,newCol2,dp);
                maxi = Math.max(maxi,cost);
            }

        }
        dp[row][col1][col2]=cherries+maxi;

        return cherries+maxi;
    }
    public int cherryPickup(int[][] grid) {
        int j = grid[0].length;
        int[][][] dp = new int[grid.length][grid[0].length][grid[0].length];
        for(int[][] outer : dp){
            for(int[] row : outer)
            Arrays.fill(row,-1);
        }
        return cherryPickUpDfs(grid ,0,0,j-1 , dp ) ;
    }
}