public class PROBLEM_MATRIX {
    public static void searchnumber_matrix(int array[][] , int key){
        int count = 0; // i = row , j = coloumn.
        for(int i = 0 ; i< array.length ; i++ ){
            for(int j = 0 ; j< array[0].length ; j++){
                if(array[i][j] == key){
                    count ++;
                }
                }
            }
        if(count == 0){
                    System.out.println("not found");
                }
                else{System.out.println("number is  found  " +count + "  times");}
        
    }

    public static void sum_of_row(int array[][] ){
        int sum = 0;
        int row = 1, coloumn = 0;
        while( row == 1 && coloumn < array[1].length){
            sum += array[row][coloumn];
            coloumn++;

        }
        System.out.println("sum is = " +sum);
    }
    //OR
    public static void sum_of_rows(int array[][] ){
        int sum = 0;
       // row is taken as 1. 
        for(int coloumn = 0; coloumn< array[0].length; coloumn++){
            sum += array[1][coloumn]; //here 1 taken for rows.

        }
        System.out.println("sum is = " +sum);
    }

    public static void transpose(int array[][]){
        int row ; int coloumn;
        for( row = 0 ; row< array.length ; row++){
            for ( coloumn = 0 ; coloumn <row  ; coloumn ++){
                //swap
                int temp = array[row][coloumn];
                array[row][coloumn] = array[coloumn][row];
                array[coloumn][row] = temp;
            }
        }
        //for printing 
        System.out.print("transposed matrix:");
        for( row = 0 ; row< array.length ; row++){
            for ( coloumn = 0 ; coloumn < array[row].length ; coloumn ++){
                System.out.print(array[row][coloumn] +" ");
            }
        }
        
    }
    public static void main(String[] args) {
        // int array[][] = { {4,7,8},{8,8,7} };
        // searchnumber_matrix(array, 70);

        int array[][] = { 
            {1,4,9},
            {11,4,3},
            {2,2,3} };

            int row = array.length;
            int coloumn = array[0].length;

            System.out.println("row no =" +row +"coloumn = "+coloumn);
        // sum_of_row(array);
        // sum_of_rows(array);


        // transpose(array);
    }
} 
