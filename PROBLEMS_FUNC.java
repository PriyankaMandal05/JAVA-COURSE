public class PROBLEMS_FUNC {
    public static boolean prime(int n){
            
            if( n==2){
                return  true;
            }
            else{
                for(int i=2;i<= Math.sqrt(n);i++){
                    if(n%i==0){
                      return false;}
                }}
                return true;
        }
        public static void print_prime(int n) {
       for(int i=2; i<=n;i++){
        if(prime(i)== true){
            System.out.println(i);
        }
       }
    }
    // CONVERTING BINARY NUMBER TO DECIMAL NUMBER.
    public static void binaryTOdecimal(int binary_num) {
        int power =0;
        int decimal =0;
        int mynum = binary_num;
        while(binary_num>0){
            int lastdigit = binary_num % 10;
            decimal = decimal + (lastdigit * (int)Math.pow(2,power));
            power++;
            binary_num = binary_num /10;
        }

System.out.println("the decimal of" +mynum + "is" +decimal);
    }
    //  CONVERTING DECIMAL NUMBER TO BINARY NUMBER.
    public static void decimalTObinary(int decimal_num) {
        int pow = 0;
        int bin_num = 0;
        int original = decimal_num;
        while(decimal_num > 0){
            int remainder = decimal_num % 2;
            bin_num = bin_num + remainder * (int)Math.pow(10,pow);
            pow ++;
            decimal_num = decimal_num /2;
        }
        System.out.println("the binary of " + original + "is" + bin_num);
        
    }
    // AVERAGE OF 3 NUMBERS
    public static int average(int a, int b,int c) {
        int avg = (a+b+c)/3;
        return avg;}

        public static boolean isEven(int n){
            
                if(n %2 ==0 ){
                    return true;
                }else{

                    return false;
                }}
            
        //  PALLINDROME CODE***
        public static void check_paLLINDROME(int n){
            int rev = 0;
            while(n>0){
                int last_d = n %10;
                rev = (rev*10)+last_d;
                n = n/10;}

                if(rev == n){
                    // return true;
                    System.out.println("pallindrome");
                }else{System.out.println("not pallindrome");

                }}


        // SUM OF DIGITS OF AN INTEGER. 
        public static int sum_of_digits( int n){
            int sum = 0;
            while(n>0){
                int lastd = n%10;
                sum = sum + lastd;
                n = n/10;
            }
            return sum;
        }

        
        

    public static void main(String[] args) {
        // print_prime(16);
        // binaryTOdecimal(10);
        // decimalTObinary(12);
        // System.out.println("average is = " +average(1,2,3));
        // System.out.println(isEven(7));
        // check_paLLINDROME(123);
        // if ( true){
        //     System.out.println( "is pallindrome");
        // }
        // else{System.out.println("not pallindrome");}

        System.out.println(sum_of_digits(150));
    }
}
