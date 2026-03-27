 public class Assignment1 {
    public static int sumOfSquares(int n) {
        if (n == 1) {
            return 1;
        }
        return n * n + sumOfSquares(n - 1);
    }

    public static void main(String[] args) {
        int n = 4;
        int result = sumOfSquares(n);
        System.out.println("Sum of squares: " + result);
    }
}
