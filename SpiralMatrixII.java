import java.util.Arrays;

public class SpiralMatrixII {

    public static int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];
        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;
        int value = 1;
        int target = n * n;

        while (value <= target) {
            for (int c = left; c <= right && value <= target; c++) {
                matrix[top][c] = value++;
            }
            top++;
            for (int r = top; r <= bottom && value <= target; r++) {
                matrix[r][right] = value++;
            }
            right--;
            for (int c = right; c >= left && value <= target; c--) {
                matrix[bottom][c] = value++;
            }
            bottom--;
            for (int r = bottom; r >= top && value <= target; r--) {
                matrix[r][left] = value++;
            }
            left++;
        }

        return matrix;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(generateMatrix(3))); // [[1, 2, 3], [8, 9, 4], [7, 6, 5]]
        System.out.println(Arrays.deepToString(generateMatrix(1))); // [[1]]
    }
}
