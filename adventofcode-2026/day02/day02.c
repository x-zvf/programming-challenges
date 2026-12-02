#include <stdio.h>
#include <stdlib.h>

#define MAX_LEN 1024 * 10

char steps[MAX_LEN];
size_t len;

void readinput() {
    char c;
    while ((c = getchar()) != EOF) {
        switch (c) {
        case 'r':
            steps[len++] = 6;
            break;
        case 'o':
            steps[len++] = 1;
            break;
        case 'y':
            steps[len++] = 2;
            break;
        case 'g':
            steps[len++] = 3;
            break;
        case 'b':
            steps[len++] = 4;
            break;
        case 'v':
            steps[len++] = 5;
            break;
        default:
            continue;
        }
        if (len == MAX_LEN) {
            exit(1);
        }
    }
}

size_t walk() {
    char c;
    int s;
    size_t i, p = 0;
    for (i = 0; i < len; i++) {
        c = steps[i];
        s = (6 + (c - (p % 6))) % 6;
        p += s > 0 ? s : 6;
    }
    return p;
}

int cmp_rev(const void *a, const void *b) {
    const char x = *(char *)a, y = *(char *)b;
    return x > y ? -1 : y > x ? 1 : 0;
}

int main(void) {
    size_t p1, p2;
    readinput();
    p1 = walk();
    qsort(steps, len, 1, cmp_rev);
    p2 = walk();

    printf("%zu\n%zu\n", p1, p2);
    return 0;
}
