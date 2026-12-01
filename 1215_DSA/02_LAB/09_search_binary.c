#include<stdio.h>

int binarySearch(int arr[] , int first, int last, int x){
    int mid;
    if (last >= first){
        mid = first + (last - first)/2;
        if (arr[mid] == x) return mid;
        if (arr[mid] > x) return binarySearch(arr, first, mid - 1, x) ;
        if (arr[mid] < x) return binarySearch(arr, mid + 1, last, x) ;
    } 
    return -1;
}

int main(){
    int arr[10]  = { 1, 2, 3, 4, 5, 6, 7, 8, 9 , 0};
    int x = 13;
    int idx = binarySearch(arr, 0, 10, x);

    if (idx != -1)
        printf("value %d found at index %d", x, idx);
    else 
        printf("value not found");
    return 0;
    
}