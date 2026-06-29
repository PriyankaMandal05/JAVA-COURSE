import java.util.*;

public class ARRAY {
    public static void update(int numbers[]) {
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = numbers[i] + 2;
        }
    }

    // LINEAR SEARCH
    public static int linear_search(int marks[], int key) {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] == key) {
                return i;
            }
        }
        return -1;
    }

    // LARGEST ARRAY (USE OF -INFINITY AND +INFINITY CONCEPT)
    public static int largest_array(int array[]) {
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > largest) {
                largest = array[i];
            }
            if (array[i] < smallest) {
                smallest = array[i];

            }
        }
        System.out.println("smallest no. is = " + smallest);
        return largest;
    }

    // BINARY SEARCH CODE
    public static int binary_search(int marks[], int key) {
        int start = 0;
        int end = marks.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (marks[mid] == key) {
                return mid;
            }

            if (marks[mid] > key) {/* search in 1st half */
                end = mid - 1;
            } else {
                start = mid + 1;
            } /* search in 2nd half */

        }
        return -1;
    }

    // REVERSE AN ARRAY
    public static void reverse_array(int array[]) {
        int start = 0;
        int end = array.length - 1;
        while (start < end) { /* we dint do <= to save time */
            int temp = array[end];
            array[end] = array[start];
            array[start] = temp;

            start ++;
            end--;}}

        // MAKING PAIRS OF AN ARRAY
        public static void pairs_of_array(int marks[]){
            int total_pairs = 0;
            for(int i=0; i< marks.length ; i++){
                int recent_number = marks[i]; /*6,7,8,9,10  */
                for( int j=i+1; j< marks.length ; j++){
                    System.out.print("(" +recent_number + "," +marks[j]+")");
                    total_pairs++;

                }
System.out.println();

}
System.out.println(total_pairs);
        }

        // TOTAL SUB-ARRAY 
        public static void sub_arrays(int number[]) {
            int tp =0;
            for(int i=0; i<number.length ;i++){
                for(int j= i;j<number.length; j++){
                    for(int k=i ;k<= j; k++){
                        System.out.print(number[k]);
                        
                    }
                    tp ++;
                    System.out.println();
                }
            }
            System.out.println(tp);
        }
        // SUM OF SUBARRAYS - I
        public static void subarray_sumI(int numbers[]){
            int recent_sum =0;
            int max_sum = Integer.MIN_VALUE;
            for(int i=0; i<=numbers.length ; i++){
                for(int j = i; j< numbers.length ; j++){
                    recent_sum = 0;
                    for(int k =i ; k<= j ; k++){
                        recent_sum += numbers[k];
                    }
                    System.out.println(recent_sum);
                    if(max_sum < recent_sum){
                        max_sum = recent_sum;
                    }
                }
            }
            System.out.println("the max sum is :" +max_sum);
        }
        // SUM OF SUBARRAYS - II
        public static void subarray_sumII(int numbers[]){
            int recent_sum =0;
            int max_sum = Integer.MIN_VALUE;
            int prefix[] = new int[numbers.length];
            
            for(int i=0 ;i< numbers.length ;i++){
                prefix[i] = i==0 ? numbers[i] : prefix[i-1] + numbers[i];

            }
            for(int i=0; i<=numbers.length ; i++){
                for(int j = i; j< numbers.length ; j++){
                    recent_sum = i==0 ? prefix[j] : prefix[j]- prefix[i-1];
                    if(max_sum < recent_sum){
                        max_sum = recent_sum;
                    }
                }
            }
            System.out.println("the max sum is :" +max_sum);
        }

        // MAX SUBARRAYIII - KADANE'S ALGORITHM
        public static void kadane(int number[]){
            int currentsum =0;
            int maxsum = Integer.MIN_VALUE;
            for(int i=0; i < number.length; i++){
                currentsum += number[i];
                if(currentsum <0){
                    currentsum =0;
                }
                maxsum = Math.max(currentsum,maxsum);
            }
System.out.println("the maxsum = " +maxsum);
        }


        // TRAPPING RAINWATER
        public static void trapping_rainwater(int height[]){
            // leftmax boundary
            int leftmax[] = new int[height.length];
            for(int i=0; i<height.length ; i++){
             leftmax[i] = i==0 ? height[0] : Math.max(height[i],leftmax[i-1]);
            }
            // rightmax boundary
            int rightmax[] = new int[height.length];
            for(int i=height.length-1; i>=0; i--){
             rightmax[i] = i==height.length-1 ? height[height.length-1] : Math.max(height[i],rightmax[i+1]);
            }
            // trapped water
            int trapped_water = 0;
            for(int i=0; i< height.length; i++){
                int waterlevel = Math.min(leftmax[i], rightmax[i]);
                trapped_water += waterlevel - height[i];
            }
System.out.println("the final water trapped is = "+ trapped_water);

        }
        // BUY AND SELL STOCKS
        public static int stocks_buysell(int prices[]){
            int buyprice = Integer.MAX_VALUE;
            int maxprofit = 0;
            // int sellday =-1;
           
            for(int i=0 ; i< prices.length; i++){
                if(buyprice < prices[i]){
                   int  profit = prices[i] - buyprice;
                    maxprofit = Math.max(maxprofit, profit);
                    
                }
                
                else{
                    buyprice = prices[i];
                }

                }
                
                return maxprofit;
                // System.out.println("the max profit is on day" +sellday);
            }
        

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int numbers[] = { 1, 2, 3 };
        // update(numbers);
        // for (int i = 0; i < numbers.length; i++) {
        // System.out.println(numbers[i]);
        // }

        // LINEAR SEARCH

        // int marks[] = { 1, 2, 3, 4, 5, 6, 7 };
        // int key = 31;
        // int index = linear_search(marks, key);
        // if (index == -1) {
        // System.out.println("not found");
        // } else {
        // System.out.println(index);
        // }

        // LARGEST ARRAY
        // int array[] = { -9,-1, 1, 2, 3, 4, 5, 6 ,12,56};
        // System.out.println("largest no. is = " +largest_array(array));

        // BINARY SEARCH
        // int marks[] = { 1, 2, 3, 4, 5 ,6};
        // int key = 3;
        // System.out.println(binary_search(marks, key));

        // REVERSE AN ARRAY
        // int array[] = { 1, 2, 3, 4, 5 };
        // reverse_array(array); 
        // for( int i=0; i<= array.length-1;i++){
        //     System.out.print(array[i]); /* we cant direct print the function as we just wrote the code for reversing. */
        // }

        // MAKING PAIRS
//         int marks[] = {6,7,8,9,10};
// pairs_of_array(marks);


// SUB-ARRAYS
// int number[] = {1,2,3,4};
// sub_arrays(number);


// MAX SUB-ARRAY SUM-I
// int number[] = {1,2,-1,-6};
// subarray_sumI(number);

// MAX SUB-ARRAY SUM-II
// int number[] = {1,-2,6,-1,3};
// subarray_sumII(number);

// KADANE - MAX SUM
// int number[] = {-2,-3,4,-1,-2,1,5,-3};
// int number[] = {-1,-2,-3,-4}; // HERE OUTPUT ALWAYS = 0. IN CASE OF ALL NEGETIVE NUMBERS.

// kadane(number);



// TRAPPING RAINWATER SUM ****
// int height[] = {4,2,0,6,3,2,5};
// trapping_rainwater(height);

// BUY AND SELL STOCKS
int prices[]= {7,1,5,3,6,4};
System.out.println("the max profit is = " +stocks_buysell(prices));
    }
}

