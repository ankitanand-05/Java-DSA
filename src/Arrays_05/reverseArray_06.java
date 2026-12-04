package Arrays_05;
// reverse of an array
public class reverseArray_06 {
    static void main() {
        int [] arr = {2,4,7,0,4,2,5,8,9};
        int n = arr.length;

        // method-1 using for loop
//        for(int i =0; i< n/2; i++){
//            int temp = arr[i];
//            arr[i] = arr[n-1-i];
//            arr[n-1-i] = temp;
//        }
//        for(int i=0;i<n;i++){
//            System.out.print(arr[i]+" ");
//        }

        // method-2 using while
        int i = 0;
        int j = n-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j]= temp;
            i++;
            j--;
        }
        // using while is known as 2 pointer approach, i & j 2 pointer is used.

        for(int e:arr){
            System.out.print(e +" ");
        }

    }
}
