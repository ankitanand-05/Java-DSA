package Sorting_08;

public class BubbleSort_01 {
    public static void print(int[] arr){
        for(int ele:arr){
            System.out.print(ele+ " ");
        }
    }
    static void main() {
        /*
              BUBBLE SORT

       Bubble Sort is a simple sorting algorithm used to arrange elements in ascending or descending order.

It works by repeatedly comparing two adjacent elements and swapping them if they are in the wrong order.


Ex:  arr = [3,7,1,0,2,6,5}
     n = arr.lenght;
for(int i=0; i<n-1; i++){
     if(arr[i]< arr[i+1]{
    int temp = arr[i];
    arr[i] = arr[i+1];
    arr[i+1] = temp;
    }
   }
    print array:  [3,1,0,2,6,5,7]  ==>  abhi pura elements sort nhi hua , sirf last elemnt correct position pr aa gya.
    Agan jaab fir se for loop chalga tohh
      [1, 0,2,3,5,6,7]  ==>  last 2 elements aapne position pr aa gya  , similarly haame n-1 times loop chalana hoga pura arrayko sort krne ke liye => use nested for loop
   */
        int[] arr = {3,7,1,0,2,6,5};
        int n = arr.length;
        print(arr);
        System.out.println();

//    method-1
//   for(int i=1; i<=n-1; i++) // n-1 times loop chalega
 // or  for(int i=0; i<n-1; i++){
//          for(int j =0; j<n-1;j++) {
//              if (arr[i] < arr[i + 1]) {
//                  int temp = arr[j];
//                  arr[j] = arr[j + 1];
//                  arr[j + 1] = temp;
//              }
//            }
//          }
        // kitna bbar code chala ==> (n-1)*(n-1)


// each loop n-1 times run ho rha  hai . But we know that in each pass( ek baar andar wala j=0 to j <n-1) . Haar pass ke end mein last se elements aapne correct position pr aa jata hai. 1st pass mein last element (7) aapne correct postion pr , 2nd pass mein 2nd last position pr 6 aa jayega, means after each pass piche se elements correct position pr aa gya
// So when i = 2 & j= n-3 hua tohh last mein 6,7 ho gya and uss time j = n-2 hoga and then 6 & 7 compare hoga which is useless because already sorted.
// So hence we will improvise out for loop.     j < n-1-i
//

        // method-2
//         for(int i=0; i<n-1; i++){
//          for(int j =0; j<n-1-i;j++) {
//              if (arr[j] > arr[j + 1]) {
//                  int temp = arr[j];
//                arr[j] = arr[j + 1];
//                  arr[j + 1] = temp;
//              }
//            }
//         }
//         print(arr);
         // esme kaam no. of times loop chalega
        // kitna baar code chala ==> n-1 + n-2 + n-3 + .....
      // so upper waale mein (n-1) * (n-1) time but esme less times chala
/*
    Abhi upper waale code mein calculate time complexity

    Best case = O(n*n)
   Average case = O(n*n)
    Worst case = O(n*n)    --> in all case same
 */

// *************************************************************

/*    How to optimise the code


now suppose kii 5th pass mein  array become [0,1,2,3,5,6,7]
then it get sorted but abhi bhi loop fir se chalega which is  wastage of time. So we will put a check mark that if array got sorted after every pass

         */

         // method-3

    for(int i=0; i<n-1; i++){
        boolean isSorted = true; // assuming it is sorted
        // cgheck array is sorted or not
        for(int j=0; j<n-1; j++){
            if(arr[j] > arr[j+1]);  // means sorted nhi hai
            isSorted= false;
            break;
        }
        if(isSorted == true) break; // swap maat kro, i wala loop katham
        // Swaping code if sorted nhi hai tohh
        for(int j =0; j<n-1-i; j++){
            if(arr[j] > arr[j+1]){
                int temp = arr[j];
                arr[j] = arr [j+1];
                arr[j+1] = temp;
            }
        }
    }

 print(arr);
/*
     Calculate time complexity

     Best case = O(n)   -->  ek baar loop cgalne pr hi pata chal gya kii already sorted hai
     Average case = O(n*n)
     Worst case = O(n*n)

 */
        /*   method-4  --> same logic as method-3 bass thora saaf code

      jaise methiod 3 mein boolean se check kr rhe the ki sort hua nhi yaha pr number of swap se check krnge
      Initally swap =0,  after every swap we will increase the swap, if at last swap=0, then already sorted , swap!=0 means swapping hua hai

      for(int i=0; i<n-1; i++){
       int swap = 0;
        for(int j=0; j<n-1-i; j+){
          if(arr[j] > arr[j+1]{
             int temp = arr[j];
                arr[j] = arr [j+1];
                arr[j+1] = temp;
                swap++;
        }
       }
       if(swap == 0) break;

        }

         */
    }
}
