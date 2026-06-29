import java.util.*;

public class BIT_MANUPILATION {
    public static int get_ith_bit(int n, int i) {
        int bitmask = 1 << i;
        // HERE THE INDEXING STARTS FROM RIGHT ***
        if ((n & bitmask) == 0) {
            return 0;

        } else {
            return 1;
        }

    }

    public static int set_ith_bit(int n, int i) { // SET MATLAB ith => 1
        int bitmask = 1 << i;
        return (n | bitmask);
    }

    public static int clear_ith_bit(int n, int i) { // CLEAR MATLAB ith => 0
        int bitmask = ~(1 << i);
        return (n & bitmask);

    }

    public static int update_ith_bit(int n, int i, int newbit) {
        // n = clear_ith_bit(n ,i );
        // int bitmask = newbit << i;
        // return bitmask | n;

        // OR

        if (newbit == 0) {
            return clear_ith_bit(n, i);
        } else {
            return set_ith_bit(n, i);
        }
    }

    public static int clear_lastith_bit(int n, int i) {
        // WE HAVE TO CLEAR ALL DIGITS TO THE RIGHT OF i
        int bitmask = (~0) << i;
        return n & bitmask;
    }

    public static int clear_rangebits(int n, int i, int j) {
        int a = (~0) << j + 1;
        int b = (1 << i) - 1; // 1 * 2^i - 1.
        int bitmask = a | b;
        return n & bitmask;
    }

    public static int check_setbit(int n) {
        int count = 0;
        while (n > 0) {
            if ((n & 1) != 0) { // AS LSB = 1 (ODD CASE)
                count++;
                // OR IF == 0 ,THEN LSB = 0 (EVEN CASE) , COUNT DOESN'T INCREASE.
                }
            n = n >> 1; // if this is inside if loop, if ==0 comes, then no shifting and n remains the
                        // same always i.e, # infinite loop.
                        // because, shifting should always take place.

        }
        return count;
    }


    public static int fast_exponential(int a , int n){
        int ans = 1;
        while(n > 0){
            if( (n & 1) != 0){
                ans = ans * a;
            }
            a = a*a;
            n = n>> 1;

            // else{ ans = ans * 1; // ELSE NOT NEEDED AS ANS * 1 = ANS ONLY . AND REST BOTH ARE COMMON FOR BOTH.
            //     a = a*a;
            //    n =  n >> 1;
            // }
            
        }
        return ans;
    }

    public static boolean number_powerof2(int n) {
        if ((n & (n - 1)) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter the no. u want to check : ");
        // int n = sc.nextInt();

        // int bitmask = 1;
        // if((n & bitmask) == 0){
        // System.out.println("even");
        // }
        // else{System.out.println("odd");}

        // System.out.println(get_ith_bit(9, 0));

        // set_ith_bit(8, 2);
        // clear_ith_bit(5, 0);

        // System.out.println(update_ith_bit(5, 1, 1));
        // System.out.println(clear_lastith_bit(15, 2));

        // System.out.println(clear_rangebits(7,0,1));

        // System.out.println(number_powerof2(8));

        // System.out.println(check_setbit(5));

        System.out.println(fast_exponential(5,3));

    }
}
