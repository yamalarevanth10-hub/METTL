public class Sum_odd {
    public static void main(String[] args){
        int n = 1234;
        int result = sumOddNumbers(n);
        System.out.println("Sum of odd numbers up to " + n + " is: " + result);
    }

    public static int sumOddNumbers(int n){
        int sum = 0;
        for(int i = 1; i <= n; i++){
            if(i % 2 != 0){
                sum += i;
            }
        }
        return sum;
    }
    
}
