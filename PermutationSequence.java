import java.util.ArrayList;
import java.util.List;

public class PermutationSequence {

    public static String getPermutation(int n, int k) {
        List<Integer> numbers = new ArrayList<>(n);
        int[] factorials = new int[n + 1];
        factorials[0] = 1;

        for (int i = 1; i <= n; i++) {
            numbers.add(i);
            factorials[i] = factorials[i - 1] * i;
        }

        int remaining = k - 1;
        StringBuilder result = new StringBuilder(n);

        for (int i = n; i >= 1; i--) {
            int blockSize = factorials[i - 1];
            int index = remaining / blockSize;
            result.append(numbers.remove(index));
            remaining %= blockSize;
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(getPermutation(3, 3)); 
        System.out.println(getPermutation(4, 9)); 
        System.out.println(getPermutation(3, 1)); 
    }
}
