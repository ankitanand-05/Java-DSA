package Arrays_05;

import java.util.Scanner;

// print the max element in array
public class ques_01 {
    static void main() {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements:");
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        for(int i = 0; i<n;i++){
            if(max<arr[i]){
                max = arr[i];
            }
        }
        System.out.println("Max element is " + max);
    }
}
