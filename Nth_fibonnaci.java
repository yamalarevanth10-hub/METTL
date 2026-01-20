class Nth_fibonacci {
    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        int n = 7;
        int result = NthFibonacci(a, b, n);
        System.out.println("The " + n + "th Fibonacci number is: " + result);

    }
    public static int NthFibonacci(int a, int b, int n) {
        int sum = 0;
        for (int i = 2; i < n; i++) {
            sum = a + b;
            a = b;
            b = sum;
        } 
        return b;  
    }
}