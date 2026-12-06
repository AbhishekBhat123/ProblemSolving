class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int count = 0;
        int max = 0;
        for(int i = 0; i<grid.length; i++){
            for(int j = 0; j<grid[0].length; j++){
                if(grid[i][j] == 1){
                    count++;
                    int val  = dfs(grid, i, j);
                    max = Math.max(max, val);
                }
            }
        }
        return count == 0? 0: max;
    }

    private int dfs(int grid[][], int i, int j){
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length || grid[i][j] == 0){
            return 0;
        }
        grid[i][j] = 0;
        return 1 + dfs(grid, i-1, j) + dfs(grid, i+1, j) + dfs(grid, i, j-1) + dfs(grid, i, j+1);
    }
}