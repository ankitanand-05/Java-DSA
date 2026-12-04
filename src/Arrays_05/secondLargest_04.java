package Arrays_05;
// find second largest in array
public class secondLargest_04 {
    static void main() {
       // int[] arr = {3,5,2,9,6,23};
        int [] arr = {1,1,2};
        int max = arr[0];
        // int smax = arr[0];  it will get wrong [10,6,4,8,,5] in this case smax = 10 and for 2nd loop it never get updated.Hence we will use
        int smax = Integer.MIN_VALUE;
//         for(int i=0;i<arr.length;i++){
//             if(max<arr[i]){
//                 max = arr[i];
//             }
//         }
//         for(int i =0;i<arr.length; i++){
//             if(smax<arr[i] && arr[i] != max) {
//                 smax = arr[i];
//             }
//         }

         // return smax;

        // method 2 using only one loop  {3,5,2,9,6,23};

        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                smax = max;
                max = arr[i];

            }
            else if  (smax<arr[i] && arr[i] != max) {
                smax = arr[i];
            }
        }
        System.out.println(smax);

 // NoTE: all the above code will get fail if there is no any 2nd largest hence, base case is necessary
if (smax == Integer.MIN_VALUE) System.out.println("No 2nd largest element");
else System.out.println("2nd largest is "+ smax);
    }
}
