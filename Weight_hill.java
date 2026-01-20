public class Weight_hill {
    public static void main(String[] args){
        int n1 = 5;
        int n2 = 10;
        int n3 = 7;
        Weight_hill object = new Weight_hill();
        int result = object.weightHill(n1, n2, n3);
        System.out.println( result);

    }
    public int weightHill(int n1, int n2, int n3){
        int totalWeight = 0;
        for(int i =1; i<=n1; i++){
            totalWeight += i;
        }
        return totalWeight;
    }
    
}
