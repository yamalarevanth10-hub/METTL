public class Unique_digit {
    public static void main(String[] args){
        int n = 1233445;
        int result = unique(n);
        System.out.println("Number of unique digits in " + n + " is: " + result);
    }
    static int unique(int n){
        int count = 0;
        int[] seen = new int[10];
        while(n > 0){
            int digit = n % 10;
            if(seen[digit] == 0){
                count++;
                seen[digit] = 1;
            }
            n = n / 10;
        }

        return count;
    }
    
}
