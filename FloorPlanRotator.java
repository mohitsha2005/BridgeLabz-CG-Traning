import java.util.Arrays;

class FloorPlanRotator {
    public static void rotateClockwise(int[][] grid) {
        if (grid == null || grid.length == 0) {
            return;
        }

        int n = grid.length;
        for (int row = 0; row < n; row++) {
            for (int col = row + 1; col < n; col++) {
                int temp = grid[row][col];
                grid[row][col] = grid[col][row];
                grid[col][row] = temp;
            }
        }

        for (int row = 0; row < n; row++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = grid[row][left];
                grid[row][left] = grid[row][right];
                grid[row][right] = temp;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        int[][] grid = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 } };

        rotateClockwise(grid);
        System.out.println("Rotate 90 Clockwise:");
        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
    }
}