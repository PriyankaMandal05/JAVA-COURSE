public class STRINGS {
    public static boolean print_vowels(String name) {
        boolean found = false;
        for (int i = 0; i < name.length(); i++) {
            // System.out.println(name.charAt(i));
            char ch = name.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
                    || ch == 'O' || ch == 'U') {
                System.out.println(ch);
                found = true;

            }
        }
        if (!found) {

            System.out.println("no vowels");
            System.out.println();
            return false;
        }
        return true;
    }

    public static boolean is_pallindrome(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                return false;
            }
        }
        return true;

    }

    public static float get_shortest_path(String direction) { // ORIGIN***
        int x = 0, y = 0; // WE HAVE STARTED FROM ORIGIN
        for (int i = 0; i < direction.length(); i++) {
            char dir = direction.charAt(i);
            // north
            if (dir == 'N') {
                y++;
            }
            // south
            else if (dir == 'S') {
                y--;
            }
            // east
            else if (dir == 'E') {
                x++;
            }
            // west
            else {
                x--;
            }

        }
        int X2 = x * x;
        int Y2 = y * y;
        float minimum_path = (float) Math.sqrt(X2 + Y2);
        return minimum_path;
    }

    public static float shortest_path(String direction, int X1, int Y1) { // FROM SOME LOCATION
        // WE HAVE STARTED FROM SOME RANDOM LOCATIONS X1 AND Y1.(THESE ARE INITIAL
        // POSITIONS)
        int X2 = X1, Y2 = Y1; // (THESE X2 AND Y2 ARE OUR CURRENT POSITIONS )--> INSIDE THIS ,WE PUT INITIAL
                              // POSITIONS , MEANS OUR CURRENT POSITION IS OUR INITIAL POSITIONS ITSELF.

        for (int i = 0; i < direction.length(); i++) {
            char dir = direction.charAt(i);
            // north
            if (dir == 'N') {
                Y2++;
            }
            // south
            else if (dir == 'S') {
                Y2--;
            }
            // east
            else if (dir == 'E') {
                X2++;
            }
            // west
            else {
                X2--;
            }

        }
        int difference_x = X2 - X1;
        int difference_y = Y2 - Y1;
        int x_square = difference_x * difference_x;
        int y_square = difference_y * difference_y;

        float minimum_path = (float) Math.sqrt(x_square + y_square);
        return minimum_path;
    }

    public static void string_builder(StringBuilder alphabet) {
        for (char ch = 'a'; ch <= 'z'; ch++) {
            alphabet.append(ch);
            System.out.println(alphabet);
        }
        System.out.println(alphabet.length());

    }

    public static void string_alphabet(String alphabet) {
        for (char ch = 'a'; ch <= 'z'; ch++) {
            alphabet += ch;
        }
        System.out.println(alphabet.length());
        System.out.println(alphabet);

    }

    public static String uppercase(String name) {
        StringBuilder uppercase_name = new StringBuilder("");

        uppercase_name.append(Character.toUpperCase(name.charAt(0)));
        for (int i = 1; i < name.length(); i++) {
            if (name.charAt(i) == ' ' && i < name.length() - 1) {
                uppercase_name.append(name.charAt(i));
                i++;
                uppercase_name.append(Character.toUpperCase(name.charAt(i)));

            } else {
                uppercase_name.append(name.charAt(i));
            }
        }

        return uppercase_name.toString();
    }

    //VERY FAMOUS QUESTION*****

    public static String compress(String letters) {
        StringBuilder compressed_string = new StringBuilder("");
        for (int i = 0; i < letters.length(); i++) {
            Integer count = 1; // HERE WE MADE COUNT AS INTEGER OBJECT, => SO THAT IT CAN LATER BE CONVERTED TO
                               // STRING EASILY
            while (i < letters.length() - 1 && letters.charAt(i) == letters.charAt(i + 1)) { // ABHI WALA i SHOULD BE EQUAL
                                                                                          // TO BAGAL WALA i
                count++;
                i++;
            }
            compressed_string.append(letters.charAt(i));
            if (count > 1) {
                compressed_string.append(count.toString());
            }
        }
        return compressed_string.toString();
    }

    public static void main(String[] args) {
        // String name = "Priyanka Mandal";
        // String name = "1234";
        // print_vowels(name);

        // String str = "racecar";
        // System.out.print(is_pallindrome(str));

        // String direction = "WNEENESENNN";
        // System.out.println(shortest_path(direction, 2, 1));

        // String subjects[] = { "math", "physics", "coding" }; // THIS IS AN STRING
        // ARRAY* => AS IT CONTAINS MULTIPLE
        // // STRINGS
        // // ***LEXICOGRAPHIC METHOD = small letter first means =>small
        // // string
        // String largest = subjects[0];
        // for (int i = 1; i < subjects.length; i++) {
        // if (largest.compareTo(subjects[i]) < 0) {
        // largest = subjects[i];

        // }
        // }
        // System.out.println(largest);

        // StringBuilder alphabet = new StringBuilder("");
        // string_builder(alphabet);

        // String alphabet = new String("");
        // string_alphabet(alphabet);

        // String name = "i will soon become my better version.";
        // System.out.println(uppercase(name));

        String letters = "aaaabbbccd";
        System.out.println(compress(letters));

    }

}
