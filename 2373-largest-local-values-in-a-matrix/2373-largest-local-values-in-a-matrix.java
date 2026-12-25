class Solution {
    public int[][] largestLocal(int[][] grid) {
        int n=grid.length;
        int[][]maxLocal=new int[n-2][n-2];
        for(int i=1;i<n-1;i++){
            for(int j=1;j<n-1;j++){
                int maxValue=Integer.MIN_VALUE;

                for(int x=-1;x<=1;x++){
                    for(int y=-1;y<=1;y++){
                        maxValue=Math.max(maxValue,grid[i+x][j+y]);
                       
                    }
                }
                 maxLocal[i-1][j-1]=maxValue;
            }
        }
        return maxLocal;
    }
}