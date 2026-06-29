public class SORTING {
    public static void bubblesort(int array[]){
        int swap = 0;
        for(int i =0 ; i<= array.length - 2; i++){ // i = no. of turns needed to sort the array.
            for(int j=0 ; j<=array.length - 2 - i ; j++){
                if(array[j] > array[j+1]){
                    //swapping
                    int temp = array[j+1];
                    array[j+1] = array[j];
                    array[j] = temp;
                    swap ++;
                }
            }
        }
        System.out.println("total swaps = " +swap );
    }

    public static void selectionsort(int array[]) {
        for(int i =0; i<= array.length -2 ; i++){
           int minimum_position = i; // current minimum position assumed to be i itself.
           for(int j= i+1;j<= array.length -1;j++){
            if(array[j] < array[minimum_position]){
                minimum_position =j;}
            }
            //SWAPPING 
            int temp = array[minimum_position];// IN SELECTION SORT, WE SWAP IN THE OUTER LOOP.
            // As we sort in outer loop , so iteration of i is used (NOT j).
            array[minimum_position] = array[i];
            array[i] = temp;

        }}

        public static void insertionsort(int array[]) {
            for(int i = 0; i< array.length ; i++){
                int temp = array[i];
                int j=i-1;
                while( j>= 0 && array[j] > temp){
                    array[j+1] = array[j];
                    j--;
                }
                array[j+1] = temp;
            }

        }


        // COUNTING SORT => FOR +VE ARRAYS ONLY AND SMALL RANGE NUMBERS.
        public static void countsort(int array[]){
            // choosing the max element of the array
            int maximum = Integer.MIN_VALUE;
            for(int i =0 ; i< array.length ; i++){
                maximum = Math.max(maximum, array[i]);
            }
            //making count array
            int count[ ] = new int [ maximum+1];
            for(int i =0 ; i<array.length ; i++){
                count[array[i]] ++ ;
            }
            //actual sorting
            int j=0 ;
            for(int i=0; i< count.length ; i++ ){
                while(count[i] > 0){
             array[j] = i;
             j++;
             count[i] -- ;}
                
            }

        }

        // SORTING PROBLEMS IN DECREASING ORDER *****
        public static void bubble_sorting(int array[]){
            for(int i=0 ; i<= array.length - 2 ; i++){

             for(int j=0 ; j<= array.length - 2 - i ; j++){
                if( array [j] < array[j+1]){
                    //sorting 
                    int temp = array[j+1];
                    array[j+1] = array[j];
                    array[j] = temp;

                }
            }}
        }

        public static void selection_sort(int array[]){
            for(int i = 0; i<= array.length - 2 ;i++){
                int maximum_position = i;
                for(int j= i+1 ; j<= array.length -1 ; j++){
                    if(array[j] > array[maximum_position]){
                        maximum_position = j;
                    }
                }
                // swapping
                int temp = array[maximum_position];
                array[maximum_position] = array[i];
                array[i] = temp;

            }
        }

        public static void insertion_sort(int array[]){
            for(int i = 0 ; i<array.length ; i++){
                int temp = array[i];
                int j = i-1;
                 while(j>= 0 && array[j] < temp){
                    array[j+1] = array[j];
                    j--;
                 }
                 array[j+1] = temp ;
            }
        }

        public static void counting_sorting(int array[]){
            //finding the largest number
            int largest = Integer.MIN_VALUE;
            for(int i =0 ; i< array.length ; i++){
                largest = Math.max(largest , array[i]);
            }
            //making the count array => for counting frequency of occuring elements.
            int count[] = new int[largest + 1];
            for(int i = 0 ;i< array.length ; i++){
                count[array[i]]++ ;
            }
            //sorting
            int j = 0 ;
            for(int i = count.length - 1 ; i>= 0; i-- ){
                while(count[i] > 0){
                    array[j] = i;
                    j++ ;
                    count[i] -- ;

                }

            }

        }

        

    
    
    public static void main(String[] args) {

        // HERE FIRST WE ARE CALLING THE FUNC, THEN APPLYING LOOP FOR FULL ARRAY AND PRINTING ARRAY.
        //NOT DIRECTLY CALLING ARRAY (INSIDE THE PRINT FUNCTION).

   
        // int array[] = {5,4,1,3,2};
        int array[] = {3, 6, 2, 1, 8, 7, 4, 5, 3, 1};
        // bubblesort(array);
        // selectionsort(array);
        insertionsort(array);
        // countsort(array);

        // ASSIGNMENT PROBLEMS
        // bubble_sorting(array);
        // selection_sort(array);
        // insertion_sort(array);
        // counting_sorting(array);
        for(int i= 0; i< array.length ; i++){
            System.out.print(array[i] +" ");

        }
    }
}
