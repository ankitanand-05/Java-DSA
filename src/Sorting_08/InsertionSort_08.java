package Sorting_08;

public class InsertionSort_08 {
    static void main() {
        /*
    Insertion Sort is a sorting algorithm that builds the sorted array one element at a time.

It works just like arranging playing cards in your hand: pick one card and insert it into its correct position.

   How the algorithm works:

Start from index 1.
Store the current element in key.
Compare key with previous elements.
Shift greater elements one position to the right.
Insert key into its correct position.
Repeat until the array is sorted.

Example:    arr = [2,3,1,5,0,9,5]
     step1:  we will always have two parts of array sorted and unsorted
     [2] &  [3,1,5,0,9,5]  --> [2] -sorted , [3,1,5,0,9,5] -unsorted
     1st element hamesa sorted
     start from element at index 1 => 3
     compare it with previous =>  3>2 true --> [2,3] -sorted

     move to next element ->  1
     compare it with previous   1>3 false (insert it into correct position)
     1>3 false swap them  ==> [2,1,3]
     again compare 1>2 , false again swap ==> [1,2,3]
     aab element 0th index par aa gya , so ove to next element

     next element is 5
     5>3 true  ==>  [1,2,3,5] , move to next -> 0

     0>5, false swap it [1,2,3,0,5] again compare 0>3  false swap [1,2,0,3,5]  and so on
     finally:  [0,1,2,3,5,5,9]

     // Insertion Sort Algorithm

      int[] arr = {2,3,1,5,0,9,5};
      for(int i=1; i<arr.length; i++){
          int j=i;
          while(j>0 && arr[j] < arr[j-1]){// agr hai tohh swap kro
              int temp = arr[j];
              arr[j] = arr[j-1];
              arr[j-1] = temp;
              j--;
          }
      }
  for(int e:arr) System.out.print(e +",");

  Time complexity: O(n)
  Best case:
  Avg case:O(n*n)
  worst case: O(n*n)
  Space complexity: O(1)

  Stability:  Stable as like Bubble sort

  */



    }
}
