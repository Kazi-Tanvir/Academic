/* DSA lab exam cheat sheet - every algorithm from your slides, in C.
   Compile: gcc -std=c99 -Wall lab_cheatsheet.c -o lab && ./lab            */
#include <stdio.h>
#include <stdlib.h>

static int failures = 0;
static void check(int ok, const char *what) {           /* tiny replacement for assert */
    if (!ok) { printf("FAIL: %s\n", what); failures++; }
}
#define CHECK(c) check((c), #c)

static void swap(int *left, int *right) {
    int temporary = *left;
    *left = *right;
    *right = temporary;
}

/* ======================= SINGLY LINKED LIST =======================
   Every function RETURNS THE (possibly new) head, so you never need Node**.
   Pattern for almost everything: use previous (behind) and current (ahead).
*/
typedef struct Node {
    int data;
    struct Node *next;
} Node;

Node *newNode(int value) {
    Node *new_node = (Node *)malloc(sizeof(Node));
    new_node->data = value;
    new_node->next = NULL;
    return new_node;
}

Node *appendNode(Node *start, int value) {          /* Create_List (add at end) */
    Node *new_node = newNode(value), *current;
    if (start == NULL) return new_node;                  /* empty list -> new node is head */
    current = start;
    while (current->next != NULL) current = current->next; /* stop AT the last node */
    current->next = new_node;
    return start;
}

void traverse(Node *start) {
    Node *current;
    for (current = start; current != NULL; current = current->next)
        printf("%d ", current->data);
    printf("\n");
}

int countNodes(Node *start) {
    int node_count = 0;
    Node *current;
    for (current = start; current != NULL; current = current->next) node_count++;
    return node_count;
}

Node *searchUnsorted(Node *start, int target_value) { /* returns node or NULL */
    Node *current;
    for (current = start; current != NULL; current = current->next)
        if (current->data == target_value) return current;
    return NULL;
}

Node *searchSorted(Node *start, int target_value) { /* ascending list, stop early */
    Node *current;
    for (current = start; current != NULL; current = current->next) {
        if (current->data == target_value) return current;
        if (target_value < current->data) return NULL; /* already passed where it would be */
    }
    return NULL;
}

Node *insertBegin(Node *start, int value) {
    Node *new_node = newNode(value);
    new_node->next = start;
    return new_node;                               /* new node is the new head */
}

Node *insertBefore(Node *start, int value, int target_value) { /* insert before target node */
    Node *previous, *current, *new_node;
    if (start == NULL) return start;
    if (start->data == target_value) return insertBegin(start, value);
    previous = start;
    current = start->next;
    while (current != NULL && current->data != target_value) {
        previous = current;
        current = current->next;
    }
    if (current == NULL) { printf("Given item is not in the list\n"); return start; }
    new_node = newNode(value);
    new_node->next = current;
    previous->next = new_node;
    return start;
}

Node *insertAtLoc(Node *start, int value, int location) { /* location is 1-based */
    Node *previous, *new_node;
    int current_location = 1;
    if (location <= 1 || start == NULL) return insertBegin(start, value);
    previous = start;
    while (previous->next != NULL && current_location + 1 < location) {
        previous = previous->next;
        current_location++;
    }
    new_node = newNode(value);
    new_node->next = previous->next;
    previous->next = new_node;
    return start;
}

Node *insertSorted(Node *start, int value) { /* list is ascending */
    Node *previous, *new_node;
    if (start == NULL || value < start->data) return insertBegin(start, value);
    previous = start;
    while (previous->next != NULL && previous->next->data < value)
        previous = previous->next;
    new_node = newNode(value);
    new_node->next = previous->next;
    previous->next = new_node;
    return start;
}

Node *deleteFirst(Node *start) {
    Node *node_to_delete;
    if (start == NULL) return start;
    node_to_delete = start;
    start = start->next;
    free(node_to_delete);
    return start;
}

Node *deleteLoc(Node *start, int location) { /* location is 1-based */
    Node *previous, *node_to_delete;
    int current_location = 1;
    if (start == NULL) return start;
    if (location == 1) return deleteFirst(start);
    previous = start;
    while (previous->next != NULL && current_location + 1 < location) {
        previous = previous->next;
        current_location++;
    }
    node_to_delete = previous->next;
    if (node_to_delete == NULL) { printf("Location not found\n"); return start; }
    previous->next = node_to_delete->next;
    free(node_to_delete);
    return start;
}

Node *deleteValue(Node *start, int target_value) {
    Node *previous, *node_to_delete;
    if (start == NULL) return start;
    if (start->data == target_value) return deleteFirst(start);
    previous = start;
    node_to_delete = start->next;
    while (node_to_delete != NULL && node_to_delete->data != target_value) {
        previous = node_to_delete;
        node_to_delete = node_to_delete->next;
    }
    if (node_to_delete == NULL) { printf("Item not in the list\n"); return start; }
    previous->next = node_to_delete->next;
    free(node_to_delete);
    return start;
}

/* ======================= BASIC SORTS (0-based arrays) ======================= */

void bubbleSort(int values[], int size) {
    int pass, position, has_swapped;
    for (pass = 0; pass < size - 1; pass++) {
        has_swapped = 0;
        for (position = 0; position < size - 1 - pass; position++)
            if (values[position] > values[position + 1]) {
                swap(&values[position], &values[position + 1]);
                has_swapped = 1;
            }
        if (!has_swapped) break;
    }
}

void selectionSort(int values[], int size) {
    int sorted_end, scan, minimum_index;
    for (sorted_end = 0; sorted_end < size - 1; sorted_end++) {
        minimum_index = sorted_end;
        for (scan = sorted_end + 1; scan < size; scan++)
            if (values[scan] < values[minimum_index])
                minimum_index = scan;
        swap(&values[sorted_end], &values[minimum_index]);
    }
}

void insertionSort(int values[], int size) {
    int sorted_index, insert_index, key;
    for (insert_index = 1; insert_index < size; insert_index++) {
        key = values[insert_index];
        sorted_index = insert_index - 1;
        while (sorted_index >= 0 && values[sorted_index] > key) {
            values[sorted_index + 1] = values[sorted_index];
            sorted_index--;
        }
        values[sorted_index + 1] = key;
    }
}

/* ======================= MERGE SORT ======================= */

void mergeHalves(int values[], int temporary[], int left_start, int middle, int right_end) {
    int left_index = left_start, right_index = middle + 1, output_index = left_start;
    while (left_index <= middle && right_index <= right_end)
        temporary[output_index++] = (values[left_index] <= values[right_index])
            ? values[left_index++] : values[right_index++];
    while (left_index <= middle) temporary[output_index++] = values[left_index++];
    while (right_index <= right_end) temporary[output_index++] = values[right_index++];
    for (output_index = left_start; output_index <= right_end; output_index++)
        values[output_index] = temporary[output_index];
}

void msort(int values[], int temporary[], int left_start, int right_end) {
    if (left_start < right_end) {
        int middle = left_start + (right_end - left_start) / 2;
        msort(values, temporary, left_start, middle);
        msort(values, temporary, middle + 1, right_end);
        mergeHalves(values, temporary, left_start, middle, right_end);
    }
}

void mergeSort(int values[], int size) {
    int *temporary;
    if (size < 2) return;
    temporary = (int *)malloc(size * sizeof(int));
    msort(values, temporary, 0, size - 1);
    free(temporary);
}

/* ======================= QUICKSORT ======================= */

/* Version 1: last element as pivot (Cormen / Lecture-3 slides) */
int partitionLast(int values[], int low, int high) {
    int pivot_value = values[high], smaller_count = low - 1, scan;
    for (scan = low; scan < high; scan++)
        if (values[scan] <= pivot_value) {
            smaller_count++;
            swap(&values[smaller_count], &values[scan]);
        }
    swap(&values[smaller_count + 1], &values[high]);
    return smaller_count + 1;
}

void quickSort(int values[], int low, int high) {
    if (low < high) {
        int pivot_index = partitionLast(values, low, high);
        quickSort(values, low, pivot_index - 1);
        quickSort(values, pivot_index + 1, high);
    }
}

/* Randomized: swap a random element into the pivot spot, then partition as usual */
void randQuickSort(int values[], int low, int high) {
    if (low < high) {
        int pivot_index;
        swap(&values[low + rand() % (high - low + 1)], &values[high]);
        pivot_index = partitionLast(values, low, high);
        randQuickSort(values, low, pivot_index - 1);
        randQuickSort(values, pivot_index + 1, high);
    }
}

/* Version 2: first element as pivot, two pointers moving inward (34-quicksort slides).
   The slide's loops use left_scan < right_scan and FAIL on e.g. {1,2};
   left_scan <= right_scan below is the safe form. */
int partitionFirst(int values[], int left, int right) {
    int pivot_value = values[left], left_scan = left + 1, right_scan = right;
    while (1) {
        while (left_scan <= right_scan && values[left_scan] < pivot_value)
            left_scan++;
        while (left_scan <= right_scan && values[right_scan] >= pivot_value)
            right_scan--;
        if (left_scan >= right_scan) break;
        swap(&values[left_scan], &values[right_scan]);
    }
    swap(&values[left], &values[right_scan]);
    return right_scan;
}

void quickSort2(int values[], int left, int right) {
    if (left < right) {
        int pivot_index = partitionFirst(values, left, right);
        quickSort2(values, left, pivot_index - 1);
        quickSort2(values, pivot_index + 1, right);
    }
}

/* ======================= COUNTING SORT & RADIX SORT (non-negative ints) ======================= */

int maxOf(int values[], int size) {
    int index, maximum_value = values[0];
    for (index = 1; index < size; index++)
        if (values[index] > maximum_value) maximum_value = values[index];
    return maximum_value;
}

void countingSort(int values[], int size) {
    int value, position, maximum_value;
    int *frequency, *sorted_values;
    if (size == 0) return;
    maximum_value = maxOf(values, size);
    frequency = (int *)calloc(maximum_value + 1, sizeof(int));
    sorted_values = (int *)malloc(size * sizeof(int));
    for (position = 0; position < size; position++)
        frequency[values[position]]++;
    for (value = 1; value <= maximum_value; value++)
        frequency[value] += frequency[value - 1];
    for (position = size - 1; position >= 0; position--) {
        sorted_values[frequency[values[position]] - 1] = values[position];
        frequency[values[position]]--;
    }
    for (position = 0; position < size; position++)
        values[position] = sorted_values[position];
    free(frequency);
    free(sorted_values);
}

void countByDigit(int values[], int size, int place_value) {
    int digit, position, frequency[10] = {0};
    int *sorted_values = (int *)malloc(size * sizeof(int));
    for (position = 0; position < size; position++)
        frequency[(values[position] / place_value) % 10]++;
    for (digit = 1; digit < 10; digit++)
        frequency[digit] += frequency[digit - 1];
    for (position = size - 1; position >= 0; position--) {
        digit = (values[position] / place_value) % 10;
        sorted_values[--frequency[digit]] = values[position];
    }
    for (position = 0; position < size; position++)
        values[position] = sorted_values[position];
    free(sorted_values);
}

void radixSort(int values[], int size) { /* LSD: units, tens, hundreds... */
    int place_value, maximum_value;
    if (size == 0) return;
    maximum_value = maxOf(values, size);
    for (place_value = 1; maximum_value / place_value > 0; place_value *= 10)
        countByDigit(values, size, place_value);
}

/* ======================= BINARY SEARCH (sorted array) ======================= */

int binarySearchRec(int values[], int low, int high, int target) {
    if (high >= low) {
        int middle = low + (high - low) / 2;
        if (values[middle] == target) return middle;
        if (values[middle] > target)
            return binarySearchRec(values, low, middle - 1, target);
        return binarySearchRec(values, middle + 1, high, target);
    }
    return -1;
}

int binarySearchIter(int values[], int size, int target) {
    int low = 0, high = size - 1, middle;
    while (low <= high) {
        middle = low + (high - low) / 2;
        if (values[middle] == target) return middle;
        if (values[middle] > target) high = middle - 1;
        else low = middle + 1;
    }
    return -1;
}

/* ======================= SELF TESTS ======================= */

static int listEquals(Node *start, const int expected[], int size) {
    int index = 0;
    for (; start != NULL; start = start->next, index++)
        if (index >= size || start->data != expected[index]) return 0;
    return index == size;
}

static void wrapQuick(int values[], int size)     { quickSort(values, 0, size - 1); }
static void wrapRandQuick(int values[], int size) { randQuickSort(values, 0, size - 1); }
static void wrapQuick2(int values[], int size)    { quickSort2(values, 0, size - 1); }

static int cmpInt(const void *left, const void *right) {
    return *(const int *)left - *(const int *)right;
}

static void testSort(const char *name, void (*f)(int[], int)) {
    int test, index, size, values[30], expected[30], failures_before = failures;
    for (test = 0; test < 2000; test++) {
        size = rand() % 30;
        for (index = 0; index < size; index++)
            expected[index] = values[index] = rand() % 50;
        qsort(expected, size, sizeof(int), cmpInt);
        f(values, size);
        for (index = 0; index < size; index++)
            if (values[index] != expected[index]) { failures++; break; }
    }
    printf("%-4s %s\n", failures == failures_before ? "OK" : "FAIL", name);
}

int main(void) {
    Node *head = NULL, *sorted_list = NULL;
    int index;
    int list_values[] = {10, 22, 5, 12, 34};
    int search_values[] = {6, 13, 14, 25, 33, 43, 51, 53, 64, 72, 84, 93, 95, 96, 97};

    /* linked list */
    for (index = 0; index < 5; index++)
        head = appendNode(head, list_values[index]);
    { int expected[] = {10, 22, 5, 12, 34};
      CHECK(listEquals(head, expected, 5) && countNodes(head) == 5); }
    CHECK(searchUnsorted(head, 12) != NULL && searchUnsorted(head, 99) == NULL);
    head = insertBegin(head, 1);
    { int expected[] = {1, 10, 22, 5, 12, 34}; CHECK(listEquals(head, expected, 6)); }
    head = insertBefore(head, 7, 5);
    { int expected[] = {1, 10, 22, 7, 5, 12, 34}; CHECK(listEquals(head, expected, 7)); }
    head = insertBefore(head, 0, 1); CHECK(head->data == 0);
    head = insertAtLoc(head, 99, 3);
    { int expected[] = {0, 1, 99, 10, 22, 7, 5, 12, 34};
      CHECK(listEquals(head, expected, 9)); }
    head = deleteLoc(head, 3);
    { int expected[] = {0, 1, 10, 22, 7, 5, 12, 34};
      CHECK(listEquals(head, expected, 8)); }
    head = deleteValue(head, 7);
    { int expected[] = {0, 1, 10, 22, 5, 12, 34};
      CHECK(listEquals(head, expected, 7)); }
    head = deleteFirst(head); CHECK(head->data == 1);
    { int insert_values[] = {40, 10, 30, 20, 50, 5};
      for (index = 0; index < 6; index++)
          sorted_list = insertSorted(sorted_list, insert_values[index]); }
    { int expected[] = {5, 10, 20, 30, 40, 50};
      CHECK(listEquals(sorted_list, expected, 6)); }
    CHECK(searchSorted(sorted_list, 30) != NULL && searchSorted(sorted_list, 6) == NULL);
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
    CHECK(binarySearchRec(search_values, 0, 14, 84) == 10 &&
          binarySearchIter(search_values, 15, 84) == 10);
    CHECK(binarySearchRec(search_values, 0, 14, 7) == -1 &&
          binarySearchIter(search_values, 15, 100) == -1);
    printf("OK   binary search\n");
    printf("%s\n", failures == 0 ? "All tests passed." : "Some tests FAILED.");
    return failures != 0;
}