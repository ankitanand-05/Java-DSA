package Arrays_05;

public class RotateArray_08 {
    static void main() {
        int arr[]= {42,8,3,-9,0,13,2,1,6,-7};
        // rotate by 2 means 1st 2 do utha kr last mein rakh do  {3,-9,0,13,2,1,6,-7,42,8};
        int n = arr.length;
        int r = 2; // rotate by 2
        int i= r;
//       while(i<n) {
//           System.out.print(arr[i] + " ");
//           i++;
//       }
//       i = 0;
//       while(i<r){
//           System.out.print(arr[i] + " ");
//           i++;
//       }
        // Not correct for all possible case like When r is negative & r is greater then array length.
        // Also using above we have just printed the array in rotated way we have not changed the original array,
      /*
       // CORRECT way :  original   {42,8,    3,-9,0,13,2,1,6,-7}

      //                 rotated    {3,-9,0,13,2,1,6,-7,   42,8}

          -->  Observe the pattern , something like 42 and 8 ko reverse krke fir se reverse

    (42,8)   and   (3,-9,0,13,2,1,6,-7)   reverse baar baar krna hai so use methods

       */

        if(r>n){
            r = r % n;
        }
        reverse(arr, 0, r - 1);
        reverse(arr, r, n - 1);
        reverse(arr, 0, n - 1);

    }

    static void reverse(int[] arr, int i, int j) {

        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

}

