import java.util.*;
public class MARTIX_ARRAY {
    public static boolean search_array(int array[][] , int key){
        for(int i = 0 ; i< array.length ; i++){
            for(int j = 0 ; j< array[0].length; j++){
               if(array[i][j] == key){
                   System.out.println("key found at (" +i +"," +j +")");
                return true ;
               }
            }
           
        }
        return false;
    }
    public static void largest_smallest(int array[][]){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        int i, j;
        for( i = 0 ; i< array.length ; i++){
            for( j = 0 ; j< array[0].length; j++){
                if(largest < array[i][j]){
                    largest = array[i][j];
                }
                if(array[i][j] < smallest){
                    smallest = array[i][j];
                }
                
            }
        }
        System.out.println("the largest number is = " + largest);
        System.out.println("the smallest number is = " + smallest);
           
           
        }

        public static void print_spiralmatrix(int array[][]){
            int startrow = 0 , startcoloumn = 0 , endrow = array.length -1 , endcoloumn = array[0].length -1 ;
            while( startrow <= endrow && startcoloumn <= endcoloumn){
                // i = row , j = coloumn.
                //top -> start row fixed
                for(int j = startcoloumn ; j<= endcoloumn ; j++ ){
                    System.out.print(array[startrow][j] +" ");
                }
                //right-> end coloumn fixed
                for(int i = startrow + 1; i<= endrow ;i++){
                     System.out.print(array[i][endcoloumn] +" ");
                }
                //bottom -> end row fixed
                for(int j = endcoloumn-1 ; j>= startcoloumn ;j--){
                    if(startrow == endrow){ // CORNER CONDITION FOR ODD MATRIX
                        break;
                    }
                     System.out.print(array[endrow][j] +" ");
                }
                //left -> start coloumn fixed
                for(int i = endrow-1 ; i>= startrow+1 ; i--){
                    if(startcoloumn == endcoloumn){ //CORNER CONDITION FOR ODD MATRIX
                        break;
                    }
                     System.out.print(array[i][startcoloumn] +" ");
                }

                startrow++ ; startcoloumn++; endrow-- ;endcoloumn--;
                
            }
        }

        public static int diagonalsum(int array[][]){ //O(n^2)
            int sum = 0;
            // for(int i = 0; i< array.length ; i++){
            //      for(int j = 0; j< array[0].length ; j++){
            //         if(i==j){     //primary diagonal
            //             sum += array[i][j];}

            //             else if(i+j == array.length-1){   //secondary diagonal
            //                 sum += array[i][j];
            //             }
            //         }
            // }
            // return sum;


            // optimised approach*** O(n)
            for(int i = 0; i < array.length ; i++){
                // primry diagonal

                 sum += array[i][i];
                 //secondary diagonal
                 if(i != array.length-1-i){
                     sum += array[i] [array.length-1-i];

                 
                }}
                return sum;

        }

        public static boolean sorted_matrix_search(int array[][] , int key){
        //     int row = array.length - 1 , coloumn = 0;
        //     while(row >= 0 && coloumn < array[0].length ){
        //         if(array[row][coloumn] == key){
        //             System.out.print("key found at (" +row +"," +coloumn +")");
        //            return true;

        //         }
        //         else if(array[row][coloumn]  > key){
        //             row -- ;

        //         }
        //         else{coloumn ++ ; }
        //     }
        //     System.out.print("key not found");
        //    return false;}



        //OR
        int row = 0 , coloumn = array[0].length - 1;
        while(row< array.length && coloumn >=0 ){
             if(array[row][coloumn] == key){
                    System.out.print("key found at (" +row +"," +coloumn +")");
                   return true;

                }
                else if(array[row][coloumn]  > key){
                    coloumn --;;

                }
                else{row ++ ; }
            }
            System.out.print("key not found");
           return false;
        }
        


    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int array[][] = new int [3][3];
        // int row = 3 , coloumn = 3;
        // // THIS LOOP IS TO TAKE THE INPUT OF MATRIX ONLY
        // for(int i = 0 ; i< row ; i++){
        //     for(int j = 0 ; j< coloumn ; j++){
        //         // array[i][j] = sc.nextInt();
        //         array[i][j] = sc.nextInt();
        //     }
           
        // }
        // // FOR OUTPUT
        // for(int i =0 ; i< row ; i++){
        //     for(int j =0 ; j< coloumn ; j++){
        //     //    System.out.print(array[i][j] +" " ); 
        //     }
        //     System.out.println();
           
        // }
        // search_array(array, 3);
        // largest_smallest(array);

// SPIRAL MATRIX 
        // int array[][] = {
        //     {1,2,3,4},
        //     {5,6,7,8},
        //     {9,10,11,12},
        //     {13,14,15,16}
        // };

        int array[][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        // print_spiralmatrix(array);
    //    System.out.println(diagonalsum(array)); 

    sorted_matrix_search(array, 5);



    }
}
