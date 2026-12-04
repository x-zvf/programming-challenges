#include <stdio.h>

char m[0xffff];
char c;
int w, i, j, k, l, a, b, x, y;

int main(void) {
    while ((m[i] = c = getchar()) > 0 && (!w || i < w * w)) {
        if (c == '\n') {
            if (!w)
                w = i;
        } else {
            m[i++] -= '.';
        }
    }
    printf("w=%d\n", w);
    for (i = 0; i < w; i++) {
        for (j = 0; j < w; j++) {
            if (m[i * w + j]) {
                for (k = i; k < w; k++) {
                    for (l = j + 1; l < w; l++) {
                        y = k - i;
                        x = l - j;
                        if (j >= y && m[k * w + l] && m[(k + x) * w + l - y] &&
                            m[(i + x) * w + j - y]) {
                            b++;
                            if (!y)
                                a++;
                        }
                    }
                }
            }
        }
    }
    printf("%d\n%d", a, b);
}
