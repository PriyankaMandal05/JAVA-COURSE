public class REVISION {
    public static void make_pairs(int array[]){
        int total_pairs = 0;
        for (int i=0; i< array.length ; i++){
            for(int j= i+1; j< array.length ; j++){
                System.out.println("(" +array[i] +"," +array[j] +")");
                total_pairs++;
            }
        }
System.out.println("total pairs = " +total_pairs);

    }

     public static void make_subarray(int array[]){
        int total_pairs = 0;
        for (int i=0; i< array.length ; i++){
            for(int j= i; j< array.length ; j++){
                for(int k =i ; k<= j ; k++){
                    System.out.print(array[k]);
                }
                System.out.println();
                total_pairs++;
            }
        }
        
System.out.println("total pairs = " +total_pairs);

    }
    public static void main(String[] args) {
        int array[] = {1,2,3,4};
        // make_pairs(array);
        make_subarray(array);
    }
    
}
