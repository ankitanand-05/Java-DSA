package Arrays_05;

// Given an sorted array arr[] of integers. Sort the array into a wave-like array (In Place). In other words, arrange the elements into a sequence such that : arr[0] ≥ arr[1] ≤ arr[2] ≥ arr[3] ≤ arr[4] ≥ ... and so on
//  ex:  Input: arr[] = [1, 2, 3, 4, 5]
////              Output: [2, 1, 4, 3, 5]
//        Input: arr[] = [2, 4, 7, 8, 9, 10]
//              Output: [4, 2, 8, 7, 10, 9]

    // observe the pattern , pattern mein saaf saaf dikh rha hai kii har 2 elements are get swapped  like (1,2) (3,4)  (9,10)   so hmm bhi swap krnge but alternate elements ko.

public class WaveArray_11 {
    static void main() {
        int arr[] = {2, 4, 7, 8, 9, 10};
        int n = arr.length;
//        for(int i = 0; i<n; i+=2){
//            int temp = arr[i];
//            arr[i] = arr[i+1];
//            arr[i+1] = temp;
//        }
        // abhi tohh yee run ho jayega because i= 0,2,4 pr swap ho jayega and when i = 6 condition false , so loop will break and we will get the output .
        // But when there is odd number of elements like {2, 4, 7, 8, 9, 10,11} then when i = 6 condition is true then arr[6] = arr[7] hoga but arr[7] tohh hai hi nhi hence it will give index out of bound error.
        // usko correct krne ke liye add 1 base case kii bhi it is at last index then break (means kuch nhi krna hai).   if(i == n-1) break  or return . Or another method is kii last index taak loop ko le kr hi maat jao --> update conition (i< n-1)

        for(int i = 0; i<n; i+=2){
          //  if(i == n-1) return; // wrong we can't use return here because return hote se direct main method katham ho jayega due to which niche jo bhi code hai for loop ke baad , yaha for each for printing the array wo execute hi nhi hoga . So arr ka output print hi nhi hoga. Hence we will use break not return
            if(i == n-1) break;
            int temp = arr[i];
            arr[i] = arr[i+1];
            arr[i+1] = temp;
        }
    for(int e: arr) System.out.print(e +" ");

    }
}
