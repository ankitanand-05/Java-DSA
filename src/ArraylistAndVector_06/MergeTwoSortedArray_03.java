package ArraylistAndVector_06;

import java.util.ArrayList;


/*
we have to merge 2 sorted array
given arr1 = [1,3,5,7]     arr2 = [2,5,8,10,13]
 final ans = [1,2,3,5,5,7,8,10,13]

logic:  Since two array will merge so size will change for that we have use dynamic array (ArrayList)
  take element from both array compare and add it into the final

  method 1 :  take element of arr1 and array 2 add it into the final array and then use sort()  method. Correct but it increases the time complexity.

 */
public class MergeTwoSortedArray_03 {
    static void main() {
        int[] a = {1, 4, 5, 7};
        int[] b = {2, 3, 5, 6, 9, 10};
        ArrayList<Integer> ans = new ArrayList<>();
        int i = 0, j = 0 ; // used for traversing in all 2 array
        int n = a.length + b.length;
        //      for (k = 0; k < n; k++) {

//                if (a[i] <= b[j]) {
//                    ans.add(a[i]);
//                    i++;
//                } else {
//                    ans.add(b[j]);
//                    j++;
//    }
//                }
        // conept is 100% correct but after sometime i = 4 hoga and wo fir a[4] ko compare krega but a[4] tohh hai hi nhi . Hence array index out of bound error dega . Therefore we will put the condition .

        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                ans.add(a[i]);
                i++;
            } else {
                ans.add(b[j]);
                j++;
            }
        }
//  while loop break hoga when a or b kisi ek ka elements katham ho jayega . Means i = a.lenght or j = b.lenght  ho gaya hoga
// if a array ke elements katham ho gya tohh b ke elements ko directly insert karo    and vice versa for b array.

//        if (a.length > b.length) {
//            ans.add(a[i]);
//            i++ ;
//        } else {
//            ans.add(b[j]);
//            j++ ;
//        }

        // OR

        if(i == a.length) {  // a array katham --> b ke bache hue elements ko add kr lo
            while(j < b.length){
               ans.add(b[j]);
               j++;
            }
        }
        if(j == b.length) {  // a array katham --> b ke bache hue elements ko add kr lo
            while(i < a.length){
                ans.add(a[i]);
                i++;
            }
        }
//  for(int k = 0; k<ans.size(); k++){
//      System.out.print(ans.get(k) + " ");
//  }   or
        System.out.println(ans);

        }
    }
