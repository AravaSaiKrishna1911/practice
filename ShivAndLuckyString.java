import java.util.*;

public class ShivAndLuckyString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        int half = n / 2;
        char[] first = s.substring(0, half).toCharArray();
        char[] second = s.substring(half).toCharArray();
        Arrays.sort(first);
        Arrays.sort(second);

        // Case 1: first[i] > second[i] for all i
        int changes1 = 0;
        int j = 0;
        for (int i = 0; i < half; i++) {
            while (j < half && first[i] > second[j]) j++;
        }
        changes1 = half - j;

        // Case 2: first[i] < second[i] for all i
        int changes2 = 0;
        j = 0;
        for (int i = 0; i < half; i++) {
            while (j < half && first[j] < second[i]) j++;
        }
        changes2 = half - j;

        // Case 3: first[i] == second[i] for all i
        int[] count1 = new int[26];
        int[] count2 = new int[26];
        for (int i = 0; i < half; i++) {
            count1[first[i] - 'a']++;
            count2[second[i] - 'a']++;
        }
        int changes3 = 0;
        for (int i = 0; i < 26; i++) {
            changes3 += Math.abs(count1[i] - count2[i]);
        }
        changes3 /= 2;

        int result = Math.min(changes1, Math.min(changes2, changes3));
        System.out.println(result);
    }
} 