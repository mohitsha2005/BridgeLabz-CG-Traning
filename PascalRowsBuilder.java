import java.util.ArrayList;
import java.util.List;

class PascalRowsBuilder {
    public static List<List<Integer>> buildPascalTriangle(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int r = 0; r < numRows; r++) {
            List<Integer> row = new ArrayList<>();
            for (int c = 0; c <= r; c++) {
                if (c == 0 || c == r) {
                    row.add(1);
                } else {
                    int sum = triangle.get(r - 1).get(c - 1) + triangle.get(r - 1).get(c);
                    row.add(sum);
                }
            }
            triangle.add(row);
        }
        return triangle;
    }

    public static void main(String[] args) {
        int rows = 5;
        List<List<Integer>> triangle = buildPascalTriangle(rows);
        for (List<Integer> row : triangle) {
            for (int i = 0; i < row.size(); i++) {
                if (i > 0) {
                    System.out.print(" ");
                }
                System.out.print(row.get(i));
            }
            System.out.println();
        }
    }
}