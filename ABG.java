public class ABG {
    public static void main(String[] args) {
        int alpha = min(164);
        int beta = min(248);
        int gamma = min(841);
        System.out.println(alpha*100 + beta*10 + gamma);
    }
    public static int min(int n) {
        int minDigit = 9;
        while (n > 0) {
            int digit = n % 10;
            if (digit < minDigit) {
                minDigit = digit;
            }
            n /= 10;
        }
        return minDigit;
    }
}
