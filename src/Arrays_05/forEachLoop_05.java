package Arrays_05;

public class forEachLoop_05 {
    static void main() {
        /*  For Each Loop
        for loop is used to execute a block of code repeatedly.
     A normal for loop gives you control over the index of an array.

Enhanced for loop (for-each loop)
The enhanced for loop (also called the for-each loop) is a simpler way to traverse or print an array or collection.

syntax:
  for (dataType variable : arrayName) {
    // Code
}
How does it work?
for (int x : arr)

  1.   int: Data type of the array elements.
  2  x: A variable that receives the current element.Just a name.
  3.  :: Means "from" or "in".
  4. arr: The array we want to traverse.

  Note: for each is only for traversing ,

  for(int i = 0; i<arr.lrngth;i++){
  arr[i]+= 5;  -->  yaha pr actual array mein change hoga
  }
BUt
  Ex:
     int[] arr = {10, 20, 30};
    for (int x : arr) {
        x = x * 2;  -->  yaha actual array ka ek copy aata hai or usme modification ho rha hota hai. Na ki original array mein.
    }
    System.out.println(Arrays.toString(arr));
             */


    }
}
