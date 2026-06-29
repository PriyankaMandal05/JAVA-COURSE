import java.util.*;

public class PROBLEM_STRINGS {
    public static String count_vowels(String user_str) {
        Integer count = 0;
        for (int i = 0; i < user_str.length(); i++) {
            char ch = user_str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count.toString();

    }

    public static void anagrams(String str1, String str2) {
        if(str1.length() != str2.length()){
            System.out.println("not anagrams");
        }
         else{

            char ch1[] = str1.toCharArray();
            char ch2[] = str2.toCharArray();
            Arrays.sort(ch1);
            Arrays.sort(ch2);
            boolean result = Arrays.equals(ch1, ch2); // WE TOOK BOOLEAN IN LEFT SIDE AS IT RETURNS THE VALUES IN TRUE
                                                      // OR FALSE.
            if (result == true) {
                System.out.println("are anagrams");
            } else {
                System.out.println("not anagrams");
            }
        }

        

    }

    

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter a string : ");
        // String user_str = sc.nextLine();
        // System.out.println(count_vowels(user_str));

        // String str = "apnacollege".replace("l", "");
        // System.out.println(str);

        String str1 = "race";
        String str2 = "carea";
        anagrams(str1, str2);


    }

}
