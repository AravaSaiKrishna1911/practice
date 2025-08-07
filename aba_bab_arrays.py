import sys

MOD = 10**9 + 7

def get_ans(N, A, B):
    # ABA arrays
    aba = [1] * N  # Single element arrays
    aba2 = [1] * N # For [i,i] arrays
    for i in range(N):
        for j in range(i):
            if A[j] <= B[i]:
                aba[i] = (aba[i] + aba[j]) % MOD
            if A[i] == B[i]:
                aba2[i] = 2  # [i], [i,i]
    total_aba = sum(aba) % MOD

    # BAB arrays
    bab = [1] * N
    for i in range(N):
        for j in range(i):
            if B[j] <= A[i]:
                bab[i] = (bab[i] + bab[j]) % MOD
    total_bab = sum(bab) % MOD

    # Count [i,i] arrays only once if A[i] == B[i]
    overlap = sum(1 for i in range(N) if A[i] == B[i])

    return (total_aba + total_bab - overlap) % MOD

def main():
    N = int(sys.stdin.readline().strip())
    A = [int(sys.stdin.readline().strip()) for _ in range(N)]
    B = [int(sys.stdin.readline().strip()) for _ in range(N)]
    print(get_ans(N, A, B))

if __name__ == "__main__":
    main() 