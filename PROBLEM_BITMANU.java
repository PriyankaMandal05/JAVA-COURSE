public class PROBLEM_BITMANU {

    public static int add_one_to_integer(int n){
        return -(~n);

    }

    public static void swap(int a, int b){
       
        a = (a ^ b);
        b = (a ^ b);
        a = (a ^ b);
       System.out.println("a = " +a +"&"+"b = " +b);

    }

   
    
    public static void main(String[] args) {
        // System.out.println(add_one_to_integer(10));
        // swap(5, 7);

        for(char ch = 'A' ; ch <= 'Z' ; ch++){
            System.out.print((char)(ch | ' '));
        }
    }
}
