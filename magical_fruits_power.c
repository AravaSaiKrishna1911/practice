#include <stdio.h>
#include <stdlib.h>

int cmp(const void *a, const void *b) {
    return (*(int *)a - *(int *)b);
}

int main() {
    int n, k;
    scanf("%d %d", &n, &k);
    int *arr = (int *)malloc(n * sizeof(int));
    long long *prefix = (long long *)malloc((n + 1) * sizeof(long long));
    for (int i = 0; i < n; i++) {
        scanf("%d", &arr[i]);
    }
    qsort(arr, n, sizeof(int), cmp);
    prefix[0] = 0;
    for (int i = 0; i < n; i++) {
        prefix[i + 1] = prefix[i] + arr[i];
    }
    long long min_spells = 1LL << 60;
    for (int i = 0; i <= n - k; i++) {
        int j = i + k - 1;
        long long cost = (long long)arr[j] * k - (prefix[j + 1] - prefix[i]);
        if (cost < min_spells) min_spells = cost;
    }
    printf("%lld\n", min_spells);
    free(arr);
    free(prefix);
    return 0;
} 