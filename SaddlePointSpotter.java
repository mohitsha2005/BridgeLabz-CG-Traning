class SaddlePointSpotter {
    public static void findSaddlePoint(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            System.out.println("No Saddle Point Found");
            return;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        for (int r = 0; r < rows; r++) {
            int minVal = grid[r][0];
            int minCol = 0;
            for (int c = 1; c < cols; c++) {
                if (grid[r][c] < minVal) {
                    minVal = grid[r][c];
                    minCol = c;
                }
            }

            boolean isColMax = true;
            for (int i = 0; i < rows; i++) {
                if (grid[i][minCol] > minVal) {
                    isColMax = false;
                    break;
                }
            }

            if (isColMax) {
                System.out.printf("Saddle Point: %d at (Row %d, Col %d)%n", minVal, r + 1, minCol + 1);
                return;
            }
        }
        System.out.println("No Saddle Point Found");
    }

    public static void main(String[] args) {
        int[][] grid = {
                { 3, 7, 8 },
                { 9, 11, 13 },
                { 15, 16, 17 } };

        findSaddlePoint(grid);
    }
}