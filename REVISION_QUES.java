public class REVISION_QUES {

    public static int matrix_rev(int array[][], int key) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                if (key == array[i][j]) {
                    count++;

                }
            }
        }
        return count;
    }

    public static int sumofsecondrow(int nums[][]) {
        int row = nums.length - 2;
        int col = 0;
        int sum = 0;
        while (col < nums[0].length) {
            sum += nums[row][col];
            col++;
        }
        return sum;
    }
    public static void swap(int nums[][], int i, int j){
        int temp = nums[i][j];
        nums[i][j]= nums[j][i];
        nums[j][i]= temp;

    }
    public static void transpose(int nums[][]){
        int i; int j;
        for( i=0;i< nums.length; i++){
           for( j=0;j< i; j++){
            swap(nums, i, j);
            
        } 
    }
    System.out.println("transposed matrix: ");
    for( i=0;i< nums.length; i++){
       for( j=0;j< nums[0].length; j++){
      System.out.print(nums[i][j] +" ");
        
    } 
    }
    }

    public static String largeststr(String fruits[]){
        String largest = fruits[0];
        for(int i =0; i< fruits.length; i++){
            if(largest.compareTo(fruits[i]) < 0){
                largest = fruits[i];
            }

        }
        return largest;
    }
     
    public static String compress(String str){
        StringBuilder sb = new StringBuilder ("");
        Integer count = 1;
        for(int i = 0; i< str.length(); i++){
            while(i < str.length()-1 && str.charAt(i) == str.charAt(i+1) ){
                count ++;
                i++;
            }
            sb.append(str.charAt(i));
            if(count > 1){
                sb.append(count.toString());
            }


        }
        return sb.toString();
    }

    public static void main(String[] args) {
        // int matrix[][] = new int [3][3];
        // int matrix[][] = {
        // { 1, 2, 3 },
        // { 4, 5, 6 },
        // { 7, 8, 9 },
        // };
        // int array[][] = { {4,7,8},{8,8,7} };
        // int key = 7;
        // System.out.println(matrix_rev(array, key));
    //     int[][] nums = { { 1, 4, 9 }, { 11, 4, 3 }, { 2, 2, 3 } };

    //    transpose(nums);
        // WRONG CODE******

        // matrix.length = for rows
        // matrix[0].length = for coloumns
        // int max = Integer.MIN_VALUE;
        // int min = Integer.MAX_VALUE;
        // int i, j;
        // int maxrow =i ;
        // int maxcol = j;
        // int minrow = i;
        // int mincol=j;

        // for ( i = 0; i < matrix.length; i++) {
        // for ( j = 0; j < matrix[0].length; j++) {
        // max = Math.max(max, matrix[i][j]);

        // min = Math.min(min, matrix[i][j]);

        // }
        // }
        // System.out.println(max);
        // System.out.println("found at " + maxrow + "," +maxcol);

        // System.out.println(min);
        // System.out.println("found at " + minrow + "," + mincol);

        // String str1 = "priya";
        // String str2 = new String ("priya");
        // if(str1.equals(str2)){
        //     System.out.println("same");
        // }else{
        //     System.out.println("not same");
        // }

        // String fruits[] = { "apple", "mango" , "grapes"};
        // System.out.println(largeststr(fruits));

        String str = " aaaabbbccd";
        System.out.println(compress(str));



    }

}
