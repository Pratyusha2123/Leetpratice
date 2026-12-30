public class PowerXN {

    public static double myPow(double x, int n) {
        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }

        double result = 1.0;
        double base = x;

        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result *= base;
            }
            base *= base;
            exp >>= 1;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(myPow(2.00000, 10)); 
        System.out.println(myPow(2.10000, 3)); 
        System.out.println(myPow(2.00000, -2)); 
    }
}
