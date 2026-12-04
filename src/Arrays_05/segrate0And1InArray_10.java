package Arrays_05;
// segregate 0's to left and 1's to the right in array.

// logic 1 : traverse and calculate the no. of 0 & 1
public class segrate0And1InArray_10 {
    static void main() {
        int[] arr = {0,1,1,0,0,0,1};
        int n = arr.length;
        int numberofZero = 0;
        int numberOfOne = 0;
        for(int e : arr){
            if(arr[e] == 0) numberofZero++;
            else numberOfOne++ ;
        }
        for(int i =0; i<n; i++){
            if(i<numberofZero) arr[i] = 0;
            else arr[i] = 1;
        }
        for(int e: arr) System.out.print(e + " ");


// logic 2: take the sum of array,jitna sum hoga utna hi 1 or baaki ka 0 hoga.

//        int sum = 0;
//        for(int i = 0; i<n; i++){
//            sum+=arr[i];
//        }
//        for(int i = 0; i<n; i++){
//            if(i<n-sum) {
//                arr[i] = 0;
//            }
//            else {
//                arr[i] = 1;
//            }
//        }
//        for(int i = 0; i<n; i++){
//            System.out.print(arr[i] +" ");
//        }

        // logic 3:  using swaping if arr[i]>arr[j] swap

    }
}
