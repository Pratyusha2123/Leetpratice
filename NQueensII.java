public class NQueensII {

    public static int totalNQueens(int n) {
        int fullMask = (1 << n) - 1;
        return backtrack(0, 0, 0, fullMask);
    }

    private static int backtrack(int cols, int diag1, int diag2, int fullMask) {
        if (cols == fullMask) {
            return 1;
        }

        int available = fullMask & ~(cols | diag1 | diag2);
        int count = 0;

        while (available != 0) {
            int bit = available & -available;
            available -= bit;

            count += backtrack(
                cols | bit,
                (diag1 | bit) << 1,
                (diag2 | bit) >>> 1,
                fullMask
            );
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(totalNQueens(4));
        System.out.println(totalNQueens(1)); 
        System.out.println(totalNQueens(8));
    }
}
