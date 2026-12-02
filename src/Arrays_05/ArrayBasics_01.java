package Arrays_05;

public class ArrayBasics_01 {
    static void main() {


         /*
         Synatx -1

         dataType[] array_name = { a,b,c,d ....}

         or    dataType array_name[] = { a,b,c,d ....}     ---> both are valid syntax
         ex:
              int[] x ={1,,7889,54,86}

              syntax-2    for creating an empty array

         int[] arr = new int[size];

         By default value
         if we have just made an empty array then all elements of the array will be zero(0)

         example:
            int[] arr = new int[5];
            then by default all elements of array will be zero

            sout(arr[0])  =>  0
            sout(arr[1])  =>  0  ==> [0 0 0 0 0]

simillarly, if array is double then output will be 0.0
    [0.0 0.0 0.0 0.0 0.0]

        TAKING INPUT OF ELEMENTS OF ARRAY

        int[] arr = new int[6];   ---> array declaration
         taking input

         for(int i = 0; i<6; i++)   or
         for(int i=0; i<arr.length(); i++ ){
         Scanner sc = new Scanner(System.in);
         int x = sc.nextInt();
         arr[i] = x;

              OR

        arr[i] = sc.nextInt();
         }

     */

        /*
        int a = 5;   --> memory mein ek integer dabba bana jisme 5 store hua and then uska name 'a' hai
        but
        int[] arr = {1,2,3,4,5}   --> eska mtlb hai kii memory mein  ek integer array bana jisme 1,2,3,4,5 value stored hai and then arr name ka ek pointer hai jisme uss array ka address stored hai . Means arr is pointing to that memory jaha array stored hai.
         */

    }
}
