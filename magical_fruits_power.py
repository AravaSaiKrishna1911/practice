n, k = map(int, input().split())
arr = list(map(int, input().split()))
arr.sort()

# Compute prefix sums
prefix = [0] * (n + 1)
for i in range(n):
    prefix[i + 1] = prefix[i] + arr[i]

min_spells = float('inf')
for i in range(n - k + 1):
    j = i + k - 1
    # Cost to make all K elements in window [i, j] equal to arr[j]
    cost = arr[j] * k - (prefix[j + 1] - prefix[i])
    min_spells = min(min_spells, cost)

print(min_spells) 