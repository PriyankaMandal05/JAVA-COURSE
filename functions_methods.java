import java.util.*;

public class functions_methods {
    public static void swap_numbers(int a, int b) {

        a = 10;
        b = 20;
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        return;
    }

    public static int product(int a, int b) {
        // a =3; /*when here we write int variables, then the func uses 3,5 everytime
        // whatever agruments we pass in main . SO EVERYTIME PRODUCT =15*/
        // b=5;
        int product = a * b;

        System.out.println("product = " + product);
        return product;
    }

    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {

            fact = i * fact;
        }
        // System.out.println(" factorial = " + fact);
        return fact;
    }

    public static int bin_coeff(int n, int r) {
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_nmr = factorial(n - r);
        int binomial_coeff = fact_n / (fact_r * fact_nmr);
        return binomial_coeff;
    }

    public static boolean prime(int n) {

        if (n == 2) {
            return true;
        } else {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean ispallindrome(int n) {
        int num = n;
        int lastdigit;
        int reverse = 0;
        while (n > 0) {
            lastdigit = n % 10;
            reverse = (reverse * 10) + lastdigit;
            n = n / 10;
        }
        if (reverse == num) {
            return true;}
            else{
return false;
            }
            
        }
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int a = 10; /*ALWAYS WRITE VALUES IN MAIN FUNC AS THEY ARE FLEXIBLE AND CAN
        // BE CHANGED LATER */
        // int b = 20;
        // swap_numbers(10,20);

        // int a =3; /*we should write int variables here so that for the diff arguments
        // , we get diff result. LIKE 15 THEN 200, etc. */
        // int b=5;
        // product(3, 5);
        // product(10, 20);

        // System.out.println("enter the number: ");
        // int n = sc.nextInt();
        // factorial(n);
        // System.out.println(" factorial = " + fact); THIS GIVES ERROR AS NO FACT
        // VARIABLE IS DEFINED HERE.
        // System.out.println(factorial(6));

        // System.out.println(bin_coeff(5, 2));

        // if(prime(3)==true){
        // System.out.println("prime");
        // }else{
        // System.out.println("not prime");
        // }

        System.out.println("enter no.");

        int n = sc.nextInt();
        System.out.println(ispallindrome(n));
       

    }
}
