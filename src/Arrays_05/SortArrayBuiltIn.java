package Arrays_05;
import java.util.Arrays;

public class SortArrayBuiltIn {

    /*    Sorting: arranging in ascending or descending order

   syntax:
     Arrays.sort(array_name);     array_name    --> name of array jisko sort krna ho

    */
    public static void print(int [] arr){
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
    }

    static void main() {
        int[] arr = {3,1,-5,89,9,0};
        print(arr);
        Arrays.sort(arr);
        System.out.println();
        print(arr);

        // output:
//        3 1 -5 89 9 0
//       -5 0 1 3 9 89
    }
}
