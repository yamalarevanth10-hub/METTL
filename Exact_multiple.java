class Exact_multiple {
    public static void main(String[] args){
        int n1 = 24;
        int n2 = 2;
        int result = exactMultiple(n1, n2);
        System.out.println("Result: " +result);
        
        }
    
    
    public static int exactMultiple(int n1, int n2){
        if(n1 == 0 || n2 == 0){
            return 3;
        }
        else if(n1 % n2 == 0){
            return 2;
        }
        else{
            return 1;
        }
    }
}
