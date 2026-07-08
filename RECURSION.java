public class RECURSION {

    public static void print_decreasingnums(int n) {
        // base case
        if (n == 1) {
            System.out.print(n);
            return; // return means -> it goes back to who called this func.
        }
        System.out.print(n + " ");
        print_decreasingnums(n - 1); // recursion =>fuction call (within function).
    }

    public static void print_increasingnums(int n) {
        // base case
        if (n == 1) {
            System.out.print(n + " ");
            return;
        }
        print_increasingnums(n - 1);
        System.out.print(n + " ");
    }

    public static int print_factorial(int n) {
        // base case
        if (n == 0) {
            return 1;
        }
        // first, we are calculating the value of n-1;
        int f_nm1 = print_factorial(n - 1);
        int f_n = n * f_nm1;
        return f_n;

    }

    public static int sum_natural_no(int n) {
        int sum = 0;
        // base case
        if (n == 1) {

            return 1;
        }
        int prev_sum = sum_natural_no(n - 1);// we need to stores this in some variable, simple calling the function
                                             // wont work.

        sum += n + prev_sum;
        return sum;

    }

    public static int fib(int n) {
        // base case (here => 2)
        if (n == 0 || n == 1) {
            return n;
        }

        int fn_minus_1 = fib(n - 1);
        int fn_minus_2 = fib(n - 2);
        int fn = fn_minus_1 + fn_minus_2;
        return fn;
    }

    public static boolean sorted_or_not(int arr[], int i) {
        // base case
        if (i == arr.length - 1) {
            return true;
        }

        if (arr[i] > arr[i + 1]) { // i => current index of array.
            return false;

        } else {
            return sorted_or_not(arr, i + 1);
        }

    }

    // public static int first_occurance(int arr[], int key, int i) {
    // // base case
    // if (i == arr.length) { // here, index comes out of array. Means, key is not
    // found in whole array.
    // return -1;
    // }

    // if (arr[i] == key ) {
    // return i ;
    // } else {
    // return first_occurance(arr, key, i + 1);
    // }
    // }

    public static int last_occurance(int arr[], int key, int i) {
        //base case
        // if(i== arr.length){
        //     return -1;
        // }
        // here, is no where key is found, the below function will return -1, this will
        // be stored in this variable.
        int key_found = last_occurance(arr, key, i + 1); // here we are calling function to compare with every value
                                                         // other than itself.

        if (key_found == -1 && arr[i] == key) { 
            return i;
        } else {
            return key_found;
        }

    }

    public static int power(int x, int n){ //x- base, n- power  // O(n)
        //base case
        if(n == 0){
            return 1;
        }

        // int x_power_nMinus1 = power(x, n-1);
        // int x_power_n = x * x_power_nMinus1;
        // return x_power_n;
        //OR

        return x * power(x, n-1);
    }

    public static int optimized_power(int x,int n){ //x- base, n- power // O(log n)
        //base case
        if(n == 0){
            return 1;
        }
        //for even power = n/2 * n/2
        //for odd power = n *  n/2 * n/2

        // int halfpower_square = optimized_power(x, n/2) * optimized_power(x, n/2); //SLOWER FUNC.
        int half_power = optimized_power(x, n/2); //by this way, method only called once.*
        int halfpower_square = half_power * half_power;

        if(n % 2 != 0){
           halfpower_square = x * halfpower_square;

        }

        return halfpower_square;

   

    }

    public static void main(String[] args) {
        // print_decreasingnums(15);
        // print_increasingnums(4);
        // System.out.println(print_factorial(6));

        // System.out.println(sum_natural_no(3));

        // System.out.println(fib(5));

        // int arr[] = {1,2,3,7,5};
        // System.out.println(sorted_or_not(arr,0));

        // int arr[] = { 1, 2, 3, 4, 5, 6, 5, 7, 6 };
        // System.out.println(first_occurance(arr, 5, 0));

        // int arr[] = { 1, 2, 3, 4, 5, 6, 5, 7, 6 };
        // System.out.println(last_occurance(arr, 5, 0));

        // System.out.println(power(2, 10));

        System.out.println(optimized_power(2, 4));

    }

}
