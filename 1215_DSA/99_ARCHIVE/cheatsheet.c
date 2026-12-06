/* DSA lab exam cheat sheet - every algorithm from your slides, in C.
   Compile: gcc -std=c99 -Wall lab_cheatsheet.c -o lab && ./lab            */
#include <stdio.h>
#include <stdlib.h>

static int failures = 0;
static void check(int ok, const char *what) {           /* tiny replacement for assert */
    if (!ok) { printf("FAIL: %s\n", what); failures++; }
}
#define CHECK(c) check((c), #c)

static void swap(int *x, int *y) { int t = *x; *x = *y; *y = t; }

/* ======================= SINGLY LINKED LIST =======================
   Every function RETURNS THE (possibly new) head, so you never need Node**.
   Pattern for almost everything: walk with  save (trailing)  and  ptr (leading).
*/
typedef struct Node {
    int info;
    struct Node *link;
} Node;

Node *newNode(int item) {
    Node *nn = (Node *)malloc(sizeof(Node));
    nn->info = item;
    nn->link = NULL;
    return nn;
}

Node *appendNode(Node *start, int item) {          /* Create_List (add at end) */
    Node *nn = newNode(item), *p;
    if (start == NULL) return nn;                  /* empty list -> new node is head */
    p = start;
    while (p->link != NULL) p = p->link;           /* stop AT the last node */
    p->link = nn;
    return start;
}

void traverse(Node *start) {
    Node *ptr;
    for (ptr = start; ptr != NULL; ptr = ptr->link) printf("%d ", ptr->info);
    printf("\n");
}

int countNodes(Node *start) {
    int num = 0;
    Node *ptr;
    for (ptr = start; ptr != NULL; ptr = ptr->link) num++;
    return num;
}

Node *searchUnsorted(Node *start, int item) {      /* returns node or NULL */
    Node *ptr;
    for (ptr = start; ptr != NULL; ptr = ptr->link)
        if (ptr->info == item) return ptr;
    return NULL;
}

Node *searchSorted(Node *start, int item) {        /* ascending list, stop early */
    Node *ptr;
    for (ptr = start; ptr != NULL; ptr = ptr->link) {
        if (ptr->info == item) return ptr;
        if (item < ptr->info) return NULL;         /* already passed where it would be */
    }
    return NULL;
}

Node *insertBegin(Node *start, int item) {
    Node *nn = newNode(item);
    nn->link = start;
    return nn;                                     /* new node is the new head */
}

Node *insertBefore(Node *start, int item, int given) {   /* insert before node holding 'given' */
    Node *save, *ptr, *nn;
    if (start == NULL) return start;
    if (start->info == given) return insertBegin(start, item);
    save = start;
    ptr = start->link;
    while (ptr != NULL && ptr->info != given) { save = ptr; ptr = ptr->link; }
    if (ptr == NULL) { printf("Given item is not in the list\n"); return start; }
    nn = newNode(item);
    nn->link = ptr;
    save->link = nn;
    return start;
}

Node *insertAtLoc(Node *start, int item, int loc) {      /* loc is 1-based: new node becomes #loc */
    Node *save, *nn;
    int count = 1;
    if (loc <= 1 || start == NULL) return insertBegin(start, item);
    save = start;
    while (save->link != NULL && count + 1 < loc) { save = save->link; count++; }
    nn = newNode(item);
    nn->link = save->link;
    save->link = nn;
    return start;
}

Node *insertSorted(Node *start, int item) {              /* list is ascending */
    Node *save, *nn;
    if (start == NULL || item < start->info) return insertBegin(start, item);
    save = start;
    while (save->link != NULL && save->link->info < item) save = save->link;
    nn = newNode(item);
    nn->link = save->link;
    save->link = nn;
    return start;
}

Node *deleteFirst(Node *start) {
    Node *tmp;
    if (start == NULL) return start;
    tmp = start;
    start = start->link;
    free(tmp);
    return start;
}

Node *deleteLoc(Node *start, int loc) {                  /* loc is 1-based */
    Node *save, *ptr;
    int count = 1;
    if (start == NULL) return start;
    if (loc == 1) return deleteFirst(start);
    save = start;
    while (save->link != NULL && count + 1 < loc) { save = save->link; count++; }
    ptr = save->link;                                    /* node to delete */
    if (ptr == NULL) { printf("Location not found\n"); return start; }
    save->link = ptr->link;                              /* NOTE: slide has a typo here */
    free(ptr);
    return start;
}

Node *deleteValue(Node *start, int item) {
    Node *save, *ptr;
    if (start == NULL) return start;
    if (start->info == item) return deleteFirst(start);
    save = start;
    ptr = start->link;
    while (ptr != NULL && ptr->info != item) { save = ptr; ptr = ptr->link; }
    if (ptr == NULL) { printf("Item not in the list\n"); return start; }
    save->link = ptr->link;
    free(ptr);
    return start;
}

/* ======================= BASIC SORTS (0-based arrays) ======================= */

void bubbleSort(int a[], int n) {
    int i, j, swapped;
    for (i = 0; i < n - 1; i++) {
        swapped = 0;
        for (j = 0; j < n - 1 - i; j++)                  /* last i items already in place */
            if (a[j] > a[j + 1]) { swap(&a[j], &a[j + 1]); swapped = 1; }
        if (!swapped) break;                             /* no swaps -> sorted (best case O(n)) */
    }
}

void selectionSort(int a[], int n) {
    int i, j, mn;
    for (i = 0; i < n - 1; i++) {
        mn = i;
        for (j = i + 1; j < n; j++)
            if (a[j] < a[mn]) mn = j;
        swap(&a[i], &a[mn]);
    }
}

void insertionSort(int a[], int n) {
    int i, j, key;
    for (j = 1; j < n; j++) {
        key = a[j];
        i = j - 1;
        while (i >= 0 && a[i] > key) { a[i + 1] = a[i]; i--; }   /* shift right */
        a[i + 1] = key;
    }
}

/* ======================= MERGE SORT ======================= */

void mergeHalves(int a[], int tmp[], int l, int m, int r) {      /* [l..m] and [m+1..r] sorted */
    int i = l, j = m + 1, k = l;
    while (i <= m && j <= r) tmp[k++] = (a[i] <= a[j]) ? a[i++] : a[j++];   /* <= keeps it stable */
    while (i <= m) tmp[k++] = a[i++];
    while (j <= r) tmp[k++] = a[j++];
    for (k = l; k <= r; k++) a[k] = tmp[k];                      /* copy back */
}

void msort(int a[], int tmp[], int l, int r) {
    if (l < r) {
        int m = (l + r) / 2;
        msort(a, tmp, l, m);
        msort(a, tmp, m + 1, r);
        mergeHalves(a, tmp, l, m, r);
    }
}

void mergeSort(int a[], int n) {
    int *tmp;
    if (n < 2) return;
    tmp = (int *)malloc(n * sizeof(int));
    msort(a, tmp, 0, n - 1);
    free(tmp);
}

/* ======================= QUICKSORT ======================= */

/* Version 1: last element as pivot (Cormen / Lecture-3 slides) */
int partitionLast(int a[], int p, int r) {
    int x = a[r], i = p - 1, j;
    for (j = p; j < r; j++)
        if (a[j] <= x) { i++; swap(&a[i], &a[j]); }
    swap(&a[i + 1], &a[r]);
    return i + 1;
}

void quickSort(int a[], int p, int r) {
    if (p < r) {
        int q = partitionLast(a, p, r);
        quickSort(a, p, q - 1);
        quickSort(a, q + 1, r);
    }
}

/* Randomized: swap a random element into the pivot spot, then partition as usual */
void randQuickSort(int a[], int p, int r) {
    if (p < r) {
        int q;
        swap(&a[p + rand() % (r - p + 1)], &a[r]);
        q = partitionLast(a, p, r);
        randQuickSort(a, p, q - 1);
        randQuickSort(a, q + 1, r);
    }
}

/* Version 2: first element as pivot, two pointers moving inward (34-quicksort slides).
   The slide's loops use "l < r" and FAIL on e.g. {1,2}; "l <= r" below is the safe form. */
int partitionFirst(int a[], int left, int right) {
    int pivot = a[left], l = left + 1, r = right;
    while (1) {
        while (l <= r && a[l] < pivot) l++;
        while (l <= r && a[r] >= pivot) r--;
        if (l >= r) break;
        swap(&a[l], &a[r]);
    }
    swap(&a[left], &a[r]);
    return r;
}

void quickSort2(int a[], int left, int right) {
    if (left < right) {
        int p = partitionFirst(a, left, right);
        quickSort2(a, left, p - 1);
        quickSort2(a, p + 1, right);
    }
}

/* ======================= COUNTING SORT & RADIX SORT (non-negative ints) ======================= */

int maxOf(int a[], int n) {
    int i, mx = a[0];
    for (i = 1; i < n; i++) if (a[i] > mx) mx = a[i];
    return mx;
}

void countingSort(int a[], int n) {
    int i, j, k;
    int *C, *B;
    if (n == 0) return;
    k = maxOf(a, n);
    C = (int *)calloc(k + 1, sizeof(int));               /* calloc zero-fills */
    B = (int *)malloc(n * sizeof(int));
    for (j = 0; j < n; j++) C[a[j]]++;                   /* C[i] = how many equal i */
    for (i = 1; i <= k; i++) C[i] += C[i - 1];           /* C[i] = how many <= i */
    for (j = n - 1; j >= 0; j--) {                       /* go BACKWARDS -> stable */
        B[C[a[j]] - 1] = a[j];                           /* -1 because we are 0-based */
        C[a[j]]--;
    }
    for (j = 0; j < n; j++) a[j] = B[j];
    free(C);
    free(B);
}

void countByDigit(int a[], int n, int exp) {             /* stable counting sort on one digit */
    int i, j, C[10] = {0};
    int *B = (int *)malloc(n * sizeof(int));
    for (j = 0; j < n; j++) C[(a[j] / exp) % 10]++;
    for (i = 1; i < 10; i++) C[i] += C[i - 1];
    for (j = n - 1; j >= 0; j--) B[--C[(a[j] / exp) % 10]] = a[j];
    for (j = 0; j < n; j++) a[j] = B[j];
    free(B);
}

void radixSort(int a[], int n) {                         /* LSD: units, tens, hundreds... */
    int exp, mx;
    if (n == 0) return;
    mx = maxOf(a, n);
    for (exp = 1; mx / exp > 0; exp *= 10) countByDigit(a, n, exp);
}

/* ======================= BINARY SEARCH (sorted array) ======================= */

int binarySearchRec(int a[], int first, int last, int x) {
    if (last >= first) {
        int mid = first + (last - first) / 2;            /* avoids overflow */
        if (a[mid] == x) return mid;
        if (a[mid] > x) return binarySearchRec(a, first, mid - 1, x);
        return binarySearchRec(a, mid + 1, last, x);
    }
    return -1;
}

int binarySearchIter(int a[], int n, int x) {
    int first = 0, last = n - 1, mid;
    while (first <= last) {
        mid = first + (last - first) / 2;
        if (a[mid] == x) return mid;
        if (a[mid] > x) last = mid - 1; else first = mid + 1;
    }
    return -1;
}

/* ======================= SELF TESTS ======================= */

static int listEquals(Node *s, const int want[], int n) {
    int i = 0;
    for (; s != NULL; s = s->link, i++)
        if (i >= n || s->info != want[i]) return 0;
    return i == n;
}

static void wrapQuick(int a[], int n)     { quickSort(a, 0, n - 1); }
static void wrapRandQuick(int a[], int n) { randQuickSort(a, 0, n - 1); }
static void wrapQuick2(int a[], int n)    { quickSort2(a, 0, n - 1); }

static int cmpInt(const void *x, const void *y) { return *(const int *)x - *(const int *)y; }

static void testSort(const char *name, void (*f)(int[], int)) {
    int t, i, n, a[30], want[30], before = failures;
    for (t = 0; t < 2000; t++) {
        n = rand() % 30;
        for (i = 0; i < n; i++) want[i] = a[i] = rand() % 50;   /* duplicates on purpose */
        qsort(want, n, sizeof(int), cmpInt);
        f(a, n);
        for (i = 0; i < n; i++)
            if (a[i] != want[i]) { failures++; break; }
    }
    printf("%-4s %s\n", failures == before ? "OK" : "FAIL", name);
}

int main(void) {
    Node *h = NULL, *s = NULL;
    int i;
    int init[] = {10, 22, 5, 12, 34};
    int b[] = {6, 13, 14, 25, 33, 43, 51, 53, 64, 72, 84, 93, 95, 96, 97};

    /* linked list */
    for (i = 0; i < 5; i++) h = appendNode(h, init[i]);
    { int w[] = {10, 22, 5, 12, 34}; CHECK(listEquals(h, w, 5) && countNodes(h) == 5); }
    CHECK(searchUnsorted(h, 12) != NULL && searchUnsorted(h, 99) == NULL);
    h = insertBegin(h, 1);     { int w[] = {1, 10, 22, 5, 12, 34};        CHECK(listEquals(h, w, 6)); }
    h = insertBefore(h, 7, 5); { int w[] = {1, 10, 22, 7, 5, 12, 34};     CHECK(listEquals(h, w, 7)); }
    h = insertBefore(h, 0, 1); CHECK(h->info == 0);
    h = insertAtLoc(h, 99, 3); { int w[] = {0, 1, 99, 10, 22, 7, 5, 12, 34}; CHECK(listEquals(h, w, 9)); }
    h = deleteLoc(h, 3);       { int w[] = {0, 1, 10, 22, 7, 5, 12, 34};  CHECK(listEquals(h, w, 8)); }
    h = deleteValue(h, 7);     { int w[] = {0, 1, 10, 22, 5, 12, 34};     CHECK(listEquals(h, w, 7)); }
    h = deleteFirst(h);        CHECK(h->info == 1);
    { int ins[] = {40, 10, 30, 20, 50, 5};
      for (i = 0; i < 6; i++) s = insertSorted(s, ins[i]); }
    { int w[] = {5, 10, 20, 30, 40, 50}; CHECK(listEquals(s, w, 6)); }
    CHECK(searchSorted(s, 30) != NULL && searchSorted(s, 6) == NULL);
    printf("OK   linked list\n");

    /* sorts */
    testSort("bubble", bubbleSort);
    testSort("selection", selectionSort);
    testSort("insertion", insertionSort);
    testSort("merge", mergeSort);
    testSort("quick (last pivot)", wrapQuick);
    testSort("quick (random)", wrapRandQuick);
    testSort("quick (first pivot)", wrapQuick2);
    testSort("counting", countingSort);
    testSort("radix", radixSort);

    /* binary search */
    CHECK(binarySearchRec(b, 0, 14, 84) == 10 && binarySearchIter(b, 15, 84) == 10);
    CHECK(binarySearchRec(b, 0, 14, 7) == -1 && binarySearchIter(b, 15, 100) == -1);
    printf("OK   binary search\n");
    printf("%s\n", failures == 0 ? "All tests passed." : "Some tests FAILED.");
    return failures != 0;
}