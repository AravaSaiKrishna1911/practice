import java.util.*;

public class MagicalFruitsPower {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(minSpells(arr, K));
    }

    private static int minSpells(int[] arr, int K) {
        Arrays.sort(arr);
        long[] prefix = new long[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }
        int minSpells = Integer.MAX_VALUE;
        for (int i = 0; i <= arr.length - K; i++) {
            int j = i + K - 1;
            // Make all K elements equal to arr[j]
            long cost = (long)arr[j] * K - (prefix[j + 1] - prefix[i]);
            minSpells = (int)Math.min(minSpells, cost);
        }
        return minSpells;
    }
}