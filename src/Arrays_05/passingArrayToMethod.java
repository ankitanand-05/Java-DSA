package Arrays_05;

public class passingArrayToMethod {
    static void main() {
        /*

        Passing an array to a method means sending an array as an argument to a method so that the method can access and process its elements.

class Main {

    // Method that accepts an array

    static void display(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        int numbers[] = {10, 20, 30, 40, 50};

        // Passing array to method
        display(numbers);
    }
}
output:
10
20
30
40
50

     Explanation:
Let's understand the program step by step:
1.int numbers[] = {10, 20, 30, 40, 50}; creates an integer array.
2.display(numbers); passes the array to the display() method.
3.static void display(int arr[]) receives the array as a parameter. --> Note: here int x[] koi dushra array nhi bana , again this x point to the same 'numbers' array.
4.The for loop accesses each element using its index.
5.All array elements are printed.

         */
    }
}
