import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String s = br.readLine();
        int half = n / 2;
        char[] first = s.substring(0, half).toCharArray();
        char[] second = s.substring(half).toCharArray();
        Arrays.sort(first);
        Arrays.sort(second);

        // Case 1: first[i] > second[i] for all i (strictly greater)
        int changes1 = 0;
        int i = 0, j = 0;
        boolean[] used = new boolean[half];
        for (i = 0; i < half; i++) {
            boolean found = false;
            for (j = 0; j < half; j++) {
                if (!used[j] && first[i] > second[j]) {
                    used[j] = true;
                    found = true;
                    break;
                }
            }
            if (!found) changes1++;
        }

        // Case 2: first[i] < second[i] for all i (strictly less)
        int changes2 = 0;
        Arrays.fill(used, false);
        for (i = 0; i < half; i++) {
            boolean found = false;
            for (j = 0; j < half; j++) {
                if (!used[j] && first[i] < second[j]) {
                    used[j] = true;
                    found = true;
                    break;
                }
            }
            if (!found) changes2++;
        }

        // Case 3: first[i] == second[i] for all i (equal)
        int[] count1 = new int[26];
        int[] count2 = new int[26];
        for (i = 0; i < half; i++) {
            count1[first[i] - 'a']++;
            count2[second[i] - 'a']++;
        }
        int matches = 0;
        for (i = 0; i < 26; i++) {
            matches += Math.min(count1[i], count2[i]);
        }
        int changes3 = half - matches;

        int result = Math.min(changes1, Math.min(changes2, changes3));
        System.out.println(result);
    }
} 