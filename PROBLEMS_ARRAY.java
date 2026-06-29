public class PROBLEMS_ARRAY {
    // ARRAY QUES 1 (cant be done by linear / binary search--> they can only search
    // a number in an array.)
    public static boolean duplicate_of_number(int integers[]) {
        for (int i = 0; i < integers.length; i++) {
            for (int j = i + 1; j < integers.length; j++) {
                if (integers[i] == integers[j]) {
                    return true;
                }
            }
        }
        return false;
    }
    // ARRAY QUES 2(VERYYYY IMPORTANT***)
    public static int Rotatedbinary_search(int numbers[], int target){
        int start =0;
        int end = numbers.length -1;
        while(start<= end){
            // int mid = start+(end - start)/2; OR
            int mid = (start+end)/2;
            if(numbers[mid] == target){
                return mid;
            }
           if(numbers[start] <= numbers[mid]){// left sorted
            if( numbers[start] <= target && target <=numbers[mid]){
                end = mid-1;
            }else{ start = mid +1;}

           }
           else{ // right sorted
            if( numbers[mid] <= target && target <= numbers[end]){
                start = mid +1;

            }else{ end = mid -1;}

           }
        }
return -1;
    }

    // array question 3
    public static int buyandsellstocks(int prices[]){
        int buying_price = Integer.MAX_VALUE;
        int maxprofit = 0;
        for(int i=0; i< prices.length; i++){
            if(buying_price < prices[i]){
                // buying_price = prices[i];
                int profit = prices[i] - buying_price;
                maxprofit = Math.max(profit, maxprofit);
            }else{
                buying_price = prices[i];
            }


        }
return maxprofit;

    }

    // ARRAY QUES 4
    public static int trapping_rainwater(int height[]){
        //leftmax boundary
        int leftmax[] = new int[height.length];
        for(int i=0 ; i< height.length ; i++){
            leftmax[i] = i==0? height[0] : Math.max(height[i],leftmax[i-1]);
        }
        //rightmax boundary
         int rightmax[] = new int[height.length];
         for(int i = height.length-1; i>=0 ;i--){
            rightmax[i] = i == height.length-1 ? height[height.length-1] : Math.max(height[i],rightmax[i+1]);
         }
         //trapped water
         int trappedwater =0;
         for(int i=0 ;i< height.length ; i++){
            int water_level = Math.min(leftmax[i],rightmax[i]);
            trappedwater += water_level - height[i];
         }
         return trappedwater;
    }

    

    public static void main(String[] args) {
        // PROBLEM 1
        // int integers[] = { 1, 2, 3, 18 };
        // System.out.println(duplicate_of_number(integers));


        // PROBLEM 2
        // int numbers[] ={4,5,6,7,0,1,2};
        // int target = 7;
        // System.out.println(Rotatedbinary_search(numbers, target));


        // PROBLEM 3
        // int prices[] = {7,1,5,3,6,4};
        // int prices[] ={7,6,4,3,1};
        // System.out.println("max profit = " +buyandsellstocks(prices));


        //PROBLEM 4
        // int height[] = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        // int height[] = {4, 2, 0, 3, 2, 5};
        // System.out.println(trapping_rainwater(height));
    }
}
