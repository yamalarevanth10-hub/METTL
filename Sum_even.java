public class Sum_even {
    public static void main(String[] args){
        int n = 1234;
        int result = sumEvenNumbers(n);
        System.out.println("Sum of even numbers up to " + n + " is: " + result);
    }

    public static int sumEvenNumbers(int n){
        int sum = 0;
        for(int i = 1; i <= n; i++){
            if(i % 2 == 0){
                sum += i;
            }
        }
        return sum;
    }
    
}
