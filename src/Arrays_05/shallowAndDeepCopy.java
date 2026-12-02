package Arrays_05;

public class shallowAndDeepCopy {
    static void main() {

        /*
          Shallow Copy
          a shallow copy copies only the refrence , not the actual object. Actual mein copy nhi bnti uska refrence copy hota hai.

          int[] arr1 = {10,20,30};
          int[] arr2 = arr1;     // shallow copy(same refrence)
          arr[2] = 15;
          sout(arr1[0]);
          sout(arr2[0]);

          # output:
          15
          15          ---->  both same

          reason memory

          arr1  ----\
                         ----> [15,20,30]      both variable point to the same array ,so changes through one are reflected in the other.
           arr2 ----/

    _______________________________________________________________________________________________

    Deep copy

    a deep copy creates a completely new object or array with the same values.

    int[] arr1 = {10,20,30}
    int[] arr2 = arr1.clone();  // deepcopy for a primitive array

    arr2[0] = 15;
    sout(arr1[0]);
    sout(arr2[0]);

    # output:
    10
    15

    memory :

    arr1 ----> [10,20,30]
    arr2 ----> [15,20,30]
        */


    }
}
