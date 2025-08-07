import java.util.*;

public class ABABabArrays {
    static final int MOD = 1000000007;

    public static int getAns(int N, int[] A, int[] B) {
        int total = 0;
        // ABA arrays
        for (int mask = 1; mask < (1 << N); mask++) {
            List<Integer> ind = new ArrayList<>();
            for (int i = 0; i < N; i++) {
                if ((mask & (1 << i)) != 0) ind.add(i);
            }
            boolean valid = true;
            for (int i = 0; i < ind.size() - 1; i++) {
                if (A[ind.get(i)] > B[ind.get(i + 1)]) {
                    valid = false;
                    break;
                }
            }
            if (valid) total = (total + 1) % MOD;
        }
        // BAB arrays
        for (int mask = 1; mask < (1 << N); mask++) {
            List<Integer> ind = new ArrayList<>();
            for (int i = 0; i < N; i++) {
                if ((mask & (1 << i)) != 0) ind.add(i);
            }
            boolean valid = true;
            for (int i = 0; i < ind.size() - 1; i++) {
                if (B[ind.get(i)] > A[ind.get(i + 1)]) {
                    valid = false;
                    break;
                }
            }
            if (valid) total = (total + 1) % MOD;
        }
        // Overlap: subtract the count of subsequences that are both ABA and BAB
        for (int mask = 1; mask < (1 << N); mask++) {
            List<Integer> ind = new ArrayList<>();
            for (int i = 0; i < N; i++) {
                if ((mask & (1 << i)) != 0) ind.add(i);
            }
            boolean validABA = true, validBAB = true;
            for (int i = 0; i < ind.size() - 1; i++) {
                if (A[ind.get(i)] > B[ind.get(i + 1)]) validABA = false;
                if (B[ind.get(i)] > A[ind.get(i + 1)]) validBAB = false;
            }
            if (validABA && validBAB) total = (total - 1 + MOD) % MOD;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = Integer.parseInt(sc.nextLine().trim());
        int[] A = new int[N];
        int[] B = new int[N];
        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(sc.nextLine().trim());
        }
        for (int i = 0; i < N; i++) {
            B[i] = Integer.parseInt(sc.nextLine().trim());
        }
        System.out.println(getAns(N, A, B));
    }
} 