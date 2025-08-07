import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Source { // Class name should be "Source" as per the snippet
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Read the first string s1
        String s1 = in.nextLine();

        // Read the second string s2
        String s2 = in.nextLine();

        // Check if lengths are different
        if (s1.length() != s2.length()) {
            System.out.println("-1");
            return;
        }

        // Reverse s1
        String s1Reversed = new StringBuilder(s1).reverse().toString();

        int replacements = 0;
        // Compare s2 with s1Reversed
        for (int i = 0; i < s2.length(); i++) {
            if (s2.charAt(i) != s1Reversed.charAt(i)) {
                replacements++;
            }
        }

        // Output the result
        System.out.println(replacements);

        in.close();
    }
}