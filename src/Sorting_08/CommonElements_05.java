package Sorting_08;

import java.util.ArrayList;
import java.util.Arrays;

/*
Given two integer arrays a[] and b[], return an array containing all elements common to both arrays in sorted order.

If an element appears multiple times in both arrays, it should appear in the output as many times as it is common to both arrays.

Example:

Input: a[] = [3, 4, 2, 2, 4] , b[] = [3, 2, 2, 7]
Output: [2, 2, 3]
Explanation: The common elements in sorted order are 2, 2, 3.

 */
public class CommonElements_05 {
    static void main() {
        int[] a = {3,4,2,2,4};
        int[] b = {3,2,2,7};

       /*
       since we have get final array in sorted, we will 1st sort the array and then get the common elements
        */
        Arrays.sort(a);
        Arrays.sort(b);
       /*
       Also while comparing both the arrays if kisi bhi array ka elements katham ho jye means last eleemnts taak aa jye then uske aage hmme search nhi krna hai... i<a.length && j<b.length  condititon

       logic:  after sorting a= [2,2,3,4,4]  , b = [2,2,3,7]
             use 2 pointer i =0 ,j=0
             i for a and j for b  , compare if a[i] == b[j] , add the element into the arr , else if (a[i] < b[j]), then i++ else j++.
        */
        ArrayList<Integer> ans = new ArrayList<>();
        int i=0, j=0;
        while(i<a.length && j<b.length){
            if(a[i] == b[j]){
                ans.add(a[i]);
                i++;
                j++;
            }
            else if(a[i] < b[j]) i++;
            else j++;
        }

        System.out.println(ans);

    }
}
