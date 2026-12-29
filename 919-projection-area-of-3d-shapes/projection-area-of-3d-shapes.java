
class Solution {
    public int projectionArea(int[][] grid) {

        int n = grid.length;

        int top = 0;
        int front = 0;
        int side = 0;

        for (int i = 0; i < n; i++) {

            int rowMax = 0;
            int colMax = 0;

            for (int j = 0; j < n; j++) {

                // Top projection
                if (grid[i][j] > 0) {
                    top++;
                }

                // Maximum height in row
                rowMax = Math.max(rowMax, grid[i][j]);

                // Maximum height in column
                colMax = Math.max(colMax, grid[j][i]);
            }

            front += rowMax;
            side += colMax;
        }

        return top + front + side;
    }
}
