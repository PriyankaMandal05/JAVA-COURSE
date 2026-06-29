import java.util.*;

public class loops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // for(int i=1;i<=4;i++){
        // for(int j=1; j<=4;j++){
        // System.out.print("*");
        // }
        // System.out.println();
        // }

        // OR

        // int i =0;
        // while(i<4){
        // System.out.println("****");
        // i++;
        // }
        // System.out.println();

        // // PRINT THE REVERSE OF A NUMBER
        // int n = 1234;
        // while(n>0){
        // int last_number = n%10;
        // System.out.print(last_number);
        // n=n/10;
        // }
        // System.out.println();

        // while(true){
        // System.out.println("enter any number");
        // int n = sc.nextInt();
        // if(n%10 == 0){
        // break;
        // }
        // System.out.println(n);
        // }
        // System.out.println("im out of this loop");

        // while(true){
        // System.out.println("enter any number");
        // int n = sc.nextInt();
        // if(n%10 == 0){
        // continue;
        // }
        // System.out.println(n);
        // }

        // PRIME NUMBER CODE

        // System.out.println("enter the number:");
        // int number = sc.nextInt();
        // boolean isprime = true;
        // if (number == 2) {
        // System.out.println("Always prime");

        // } else {
        // for (int i = 2; i <= number - 1; i++) { /* also can use i<= Math.sqrt(number)
        // * WE SHOULD NOT USE PRINT STATEMENT INSIDE THE LOOP BECAUSE IT WILL
        // * PRINT WHETHER P/NP FOR EVERY i
        // */
        // if (number % i == 0) {
        // isprime = false;

        // } }
        // if(isprime == true){
        // System.out.println("PRIME");
        // }
        // else {
        // System.out.println("not prime");
        // }

        // }

        // PRACTICE QUESTIONS***
        // PROBLEM 2
        // int[] n = { 1, 2, 3, 4, 5, 6 }; /* this is an array */
        // int sumeven = 0;
        // int sumodd = 0;
        // for (int i = 0; i < n.length; i++) {
        // if (n[i] % 2 == 0) {
        // sumeven = sumeven + n[i];
        // } else {
        // sumodd = sumodd + n[i];
        // }
        // }

        // System.out.println("even sum = " + sumeven);
        // System.out.println("odd sum = " + sumodd);

        // FACTORIAL PROBLEM
        // System.out.println("enter the number of which u want a factorial :");
        // int n = sc.nextInt();
        // int fact = 1;
        // for(int i=1;i<=n; i++) {
        // fact = fact *i;
        // }
        // System.out.println(fact);

        // MULTIPLICATION TABLE
        // System.out.println("enter the number of which u want a table :");
        // int n = sc.nextInt();

        // for (int i = 1; i <= 10; i++) {
        // int multiply = n * i;
        // System.out.println(+n + "*" + i + "=" + multiply);
        // }

        // IMPORTANT METHOD*** FOR SUM OF EVEN / ODD INTEGERS.
        // System.out.println("how many no. u want to enter? : ");
        // int n = sc.nextInt();
        // int evensum =0; int oddsum =0;
        // for(int i = 0 ; i< n ; i++){
        // System.out.println("enter the nos.");
        // int num = sc.nextInt();

        // if(num%2 == 0){
        // evensum += num;
        // }
        // else{oddsum += num;}

        // }
        // System.out.println("even sum = "+evensum);
        // System.out.println("odd sum = "+oddsum);




        // BY DO-WHILE LOOP.
        // int num;
        // int evensum = 0;
        // int oddsum = 0;
        // int choice;
        // do {
        //     System.out.println("enter the no.");
        //     num = sc.nextInt();

        //     if (num % 2 == 0) {
        //         evensum += num;

        //     } else {
        //         oddsum += num;
        //     }
            
        //     System.out.println("do u want to continue? press 1-yes / 0-no");
        //     choice = sc.nextInt();

        // } while (choice == 1);
        // System.out.println("even sum = " + evensum);
        // System.out.println("odd sum = " + oddsum);


        int factorial = 1;
        int num = sc.nextInt();
        // for(int i = num; i>=1;i--){
        //     factorial *= i;
        // }
        while(num>=1){
            factorial*=num;
            num --;
        }
        System.out.println("fact = "+factorial);

    }
}
