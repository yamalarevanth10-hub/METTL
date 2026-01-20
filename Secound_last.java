public class Secound_last {
    public static void main(String[] args){
        int n = 12345;
        int result = secoundLastDigit(n);
        System.out.println("Secound last digit is: " +result);
    }
    public static int secoundLastDigit(int n){
        if(n<10){
            return -1;
        }
        int lastDigit = n % 10;
        n = n / 10;
        int secoundLastDigit = n % 10;
        return secoundLastDigit;

    }


    
}
