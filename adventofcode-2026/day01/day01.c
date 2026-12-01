#include <inttypes.h>
#include <stddef.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define SELECTN 3

int main(int argc, char **argv) {
    uint64_t n, fal = 0, max = 100;
    uint64_t *freqs = NULL;
    uint64_t mins[SELECTN] = {0};
    uint64_t maxs[SELECTN] = {0};
    uint64_t minc[SELECTN] = {0};
    uint64_t maxc[SELECTN] = {0};
    size_t i, j, k, c;
    uint64_t p1, p2;

    (void)argc;
    (void)argv;

    while (scanf("%" PRIu64, &n) != EOF) {
        if (n > max) {
            max = n;
        }
        if (fal <= max) {
            freqs = realloc(freqs, sizeof(uint64_t) * (max + 1));
            memset(freqs + fal, 0, sizeof(uint64_t) * (max - fal));
            fal = max;
        }
        freqs[n] += 1;
    }
    for (i = 0; i < SELECTN; i++) {
        minc[i] = -1ull;
    }

    for (i = 0; i < max; i++) {
        c = freqs[i];
        if (c == 0) {
            continue;
        }
        for (j = 0; j < SELECTN; j++) {
            if (c <= minc[j]) {
                for (k = SELECTN - 1; k > j; k--) {
                    minc[k] = minc[k - 1];
                    mins[k] = mins[k - 1];
                }
                minc[j] = c;
                mins[j] = i;
                break;
            }
        }
        for (j = 0; j < SELECTN; j++) {
            if (c >= maxc[j]) {
                for (k = SELECTN - 1; k > j; k--) {
                    maxc[k] = maxc[k - 1];
                    maxs[k] = maxs[k - 1];
                }
                maxc[j] = c;
                maxs[j] = i;
                break;
            }
        }
    }
    p1 = maxs[0];
    p2 = mins[0];
    for (i = 1; i < SELECTN; i++) {
        p1 *= maxs[i];
        p2 *= mins[i];
    }
    printf("%lu\n%lu\n", p1, p2);
    return 0;
}
