public class Sum_digit {
    public static void main(String[] args){
        int n = 12345;
        int result = sumOfDigits(n);
        System.out.println("Sum of digits in " + n + " is: " + result);
    }

    public static int sumOfDigits(int n){
        int sum = 0;
        while(n > 0){
            int digit = n % 10;
            sum += digit;
            n = n / 10;
        }
        return sum;
    }
    
}
