class Is_odd {
    public static boolean isOdd(int n){
        if(n % 2 != 0){
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args){
        int n = 7;
        System.out.println(n + " is odd: " + isOdd(n));
    }
    
}
