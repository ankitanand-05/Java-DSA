package Sorting_08;

public class StabilityOfBubbleAndSelectionSort_07 {
    static void main() {
        /*
        int[] arr = { 3,2,5,6,1,8,5,9};
        Sort it using bubble and selection sorting
         Here there is two 5 which is at index 2 and 6.
         Assume 1st 5 as 5(a)  and 2nd 5 as 5(b)
          int[] arr = { 3,2,5(a),6,1,8,5(b),9};

       By bubble:   [1,2,3,5(a),5(b),6,7,8,9]
       By selection: [1,2,3,5(b),5(a),6,7,8,9]
       As we can see clearly that both 5 is of same, but in selection sorting it does not maintain the order, so selection sort is considered as unstable

       Bubble Sort: Stable
Maintains the relative order of equal elements.
Swaps adjacent elements only when the left element is greater than the right element (>).
Equal elements are not swapped.

 Selection Sort: Unstable
May change the relative order of equal elements.
It selects the minimum element and swaps it with the first unsorted element
This swap can disturb the order of equal elements

Bubble Sort is Stable, whereas Selection Sort is Unstable (by default).
        */
    }
}
