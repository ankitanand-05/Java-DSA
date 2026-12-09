package Sorting_08;

public class SelectionSort_03 {
    static void main() {
        /*
   Selection Sort is a simple sorting algorithm that sorts an array by repeatedly finding the smallest element from the unsorted part and placing it at the correct position.

  In simple words:

Find the smallest element.
Swap it with the first element of the unsorted part.
Move to the next position.
Repeat until the array is sorted.

Log in

what is selection sort and how it is different from bubble sort

1. What is Selection Sort?
Selection Sort is a simple sorting algorithm that sorts an array by repeatedly finding the smallest element from the unsorted part and placing it at the correct position.

In simple words:

Find the smallest element.
Swap it with the first element of the unsorted part.
Move to the next position.
Repeat until the array is sorted.

Example
Suppose we have an array:
[64, 25, 12, 22, 11]
Pass 1: Find the smallest element (11) and swap it with 64.
[11, 25, 12, 22, 64]
Pass 2: Find the smallest element in the remaining array (12) and swap it with 25.
[11, 12, 25, 22, 64]
Pass 3: Find the smallest element (22) and swap it with 25.
[11, 12, 22, 25, 64]
Pass 4: The remaining elements are already sorted.
Sorted array:
 [11, 12, 22, 25, 64]


Bubble Sort is a sorting algorithm that repeatedly compares two adjacent elements and swaps them if they are in the wrong order.
In simple words:
Compare the first two elements.
Swap them if the first is greater than the second.
Move to the next pair.
Repeat until the array is sorted.

Main difference to remember b/w both:
Selection Sort:
Find minimum → Swap
Selects the smallest element and puts it in its correct position.

Bubble Sort:
Compare adjacent → Swap
Moves larger elements towards the end through repeated adjacent swaps.

-->  Bubble sorting mein maximum time hmm swapping krte hai, adjacent elements ka.....

         */

        // using selection sort:
        int[] arr = {5,-2,6,7,2,0,7,2};
        int n = arr.length;

        /*    Steps:

        find the smallest and put it on correct position by swaping it with 1st element (at starting , because sabse chota sabse aage).
        {5,-2,6,7,2,0,7,2} -->0th index to last, smallest it -2 , so swap it with 1st element  {-2,5,6,7,2,0,7,2}
        Now consider {5,6,7,2,0,7,2} as new element again find the smallest and swap it with 1st element
       {-2, 5,6,7,2,0,7,2} --> so 1st element to last, smallest 0, swap it with 5
         {-2,0,6,7,2,5,7,2} ..... and so on now check from 2nd index to last ... So use j=i in inner loop

         now since haame swap krna hai minimum and correct position waale element ko therefore haame minimum element ka index bhi pata karna hoga
         int mnidx --> minimum index(store index of minimum element)

         */
       for(int i=0; i<n-1; i++){
        int min = Integer.MAX_VALUE;
        int mnidx = -1;
            for(int j=i; j<n; j++){ // j=i
                if(arr[j] < min){
                    min = arr[j];
                    mnidx = j;
                }
            }
       // swap
           int temp = arr[i];
            arr[i] = arr[mnidx];
            arr[mnidx] = temp;
        }
       // print
        for(int e: arr){
            System.out.print(e + ",");
        }
    }
}
