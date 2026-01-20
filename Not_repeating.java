class Not_repeating {
    public static void main(String[] args){
        int num = 1223334444;
        int result = Notrepeating(num);
        System.out.println(result);

    }
    public static int Notrepeating(int n){
        int [] count = new int[10];
        while (n > 0){
            int digit = n % 10;
            count[digit]++;
            n /= 10;
        }
        int result=0;
        for (int i = 0; i < 10; i++){
            if (count[i] == 1){
                result++;
            }
        }
        return result;

    }
    
}
