package Sorting_08;
/*
Given an integer array containing distinct elements, arr[] and an integer k, find and return the kth smallest element in the given array.
Built-in sorting not allowed.

Examples :
Input: arr[] = [10, 5, 4, 3, 48, 6, 2, 33, 53, 10], k = 4
Output: 5
Explanation: 4th smallest element in the given array is 5.
 */
public class kthSmallest_06 {
    static void main() {
        int[] arr = {10, 5, 4, 3, 48, 6, 2, 33, 53,2, 10 };
        int k = 4;

        /*
        logic:  We will use the selection sorting because we know in selection sort in 1st pass we will get the smallest(1st smallest), and in 2nd pass 2nd smallest ,
        Simillarly on kth pass we will get the kth smallest element.
        Code same as of selection sorting.
         */

        for(int i=0; i<k; i++){
            int min = Integer.MAX_VALUE;
            int mnidx=-1;
            for(int j=i; j<arr.length; j++){
                if(arr[j] < min){
                    min = arr[j];
                    mnidx = j;
                }
            }
            // swap
            int temp = min;
            arr[mnidx] = arr[i];
            arr[i] = min;
        }
//        print(arr);
        System.out.println(arr[k-1]);
    }
}
