public class Sum_twodigit {

    public static void main(String[] args){
        int n = 12345;
        int result = sumOfTwoDigitNumbers(n);
        System.out.println("Sum of two digit numbers in " + n + " is: " + result);
    }

    public static int sumOfTwoDigitNumbers(int n){
        int sum = 0;
        while(n > 0){
            int digit = n % 10;
            if(digit >= 10 && digit <= 99){
                sum += digit;
            }
            n = n / 10;
        }
        return sum;
    }
}