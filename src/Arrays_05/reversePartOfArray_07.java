package Arrays_05;
// Reversing some parts of array
public class reversePartOfArray_07 {
    static void main() {
        int arr[]= {42,8,3,-9,0,13,2,1,6,-7};
        // reverse form index 2 to 6   output: {42,8,2,13,0,-9,3,1,6,-7}

        int n = arr.length;
        int i = 2, j =6;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;

        }
        for (int e : arr){
            System.out.print(e + " ");
        }

        // for loop se krna is calculative
    }
}
