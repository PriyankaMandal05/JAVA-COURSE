import java.util.*;

public class conditions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int a =39;
        // int b=3;
        // if(a>b){
        // System.out.println("a");
        // }
        // else if(a==b){
        // System.out.println("none is greater . They are equal");
        // }
        // else{System.out.println("b");}

        // int a =1;
        // int b =3 ;
        // int c=6;
        // if(a>b && a>c){
        // System.out.println("a is largest");
        // }
        // else if(b>c){
        // System.out.println("b is largest");
        // }
        // else{System.out.println("c is largest");}

        // // USING TERNARY OPERATOR
        // int marks = 32;
        // String result = (marks >= 33)? "pass" : "fail";
        // System.out.println(result);

        // System.out.println("enter first number");
        // int a = sc.nextInt();
        // System.out.println("enter second number");
        // int b = sc.nextInt();
        // System.out.println("enter the operation:");
        // char ch = sc.next().charAt(0);
        // switch(ch){
        // case '+' : System.out.println(a+b);
        // break;
        // case '-' : System.out.println(a-b);
        // break;
        // case '*' : System.out.println(a*b);
        // break;
        // case '/' : System.out.println(a/b);
        // break;
        // case '%' : System.out.println(a%b);
        // break;
        // default: System.out.println("not a valid operator");

        // }

        // PROBLEM 3
        // int week = sc.nextInt();
        // switch(week){
        // case 1 : System.out.println("monday");
        // break;
        // case 2 : System.out.println("tuesday");
        // break;
        // case 3 : System.out.println("wednesday");
        // break;
        // case 4 : System.out.println("thursday");
        // break;
        // case 5 : System.out.println("friday");
        // break;
        // case 6 : System.out.println("saturday");
        // break;
        // case 7: System.out.println("sunday");
        // break;
        // default: System.out.println("not a valid day");

        // }

        // PROBLEM 5 -> LEAP YEAR******** VERY IMPORTANT
        System.out.println("enter the year:");
        int year = sc.nextInt();
        if ((year % 4) == 0 && (year % 100 != 0 || year % 400 == 0)) {
            System.out.println("leap year");
        }

        else {
            System.out.println("not a leap year");
        }

    }
}
