package Sorting_08;
// Move all the zero's of an array to end and all non-zero elements should be same order.
// Ex :   [2,-7,9,0,1,0,4,-5,23,0]
// output: [2,-7,9,1,4,-5,23,0,0,0]

import java.util.ArrayList;

public class MoveZerosToEnd_02 {

    public static void print(int[] arr){
        for(int ele :arr){
            System.out.print(ele +",");
        }
    }

    static void main() {
        int[] arr = {2,-7,9,0,1,0,4,-5,23,0,67,0,43};
        int n = arr.length;
        print(arr);
        System.out.println();
//        for(int i=0; i<n-1; i++){ // same n-1 times chalega to arrange
//            // base case kahi phle se tohh arranged nhi hai
//            int swap = 0;
//            for(int j =0; j<n-1-i; j++){
//                if(arr[j] == 0){ // swap kro
//                    int temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                    swap ++;
//                }
//            }
//            if(swap ==0 ) break;
//        }
//        print(arr);

        // output:  2 -7 9 1 4 -5 23 67 43 0 0 0 0   correct output

        // But generate : Your program took more time than expected.
          //Hint : Please optimize your code and submit again.

// Therefore to solve this we, will use more space , as we know when on increasing space we can decrese the time

        /*
        How it can be done
         we will travel and count no. of zero in arr
         make a new arraylist and push non zero into it
         And add zero
         Add it back to the given arr
         */

        int count = 0;
        ArrayList<Integer> newArr= new ArrayList<>();
        for(int i = 0; i<n; i++){
            if(arr[i] == 0) count++;
            else{
                newArr.add(arr[i]);
            }
        }
       // number of zero's count ho gya and non zero arraylist mein add ho gya .Now 0's ko add kro arraylist mein
       for(int j =1; j<=count; j++){
           newArr.add(0);
       }

       // System.out.println(newArr);  // output:  [2, -7, 9, 1, 4, -5, 23, 67, 43, 0, 0, 0, 0]
        // if it is told ki same array, then replace this newArr into given array

        for(int i =0; i<n; i++){
            arr[i] = newArr.get(i);
        }
        print(arr);
    }
}
