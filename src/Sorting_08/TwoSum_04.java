package Sorting_08;

import java.util.Arrays;

// Sum of two = target
// method-1 , aleady covered using nested loop
/*
    for(int i = 0; i<arr.length;i++){
            for(int j = i+1; j<arr.length;j++){
                if(arr[i] + arr[j] == target){
                    return true; // directly
                }
            }
        }
        return false;

        prblm: Time complexity = O(n*n)

 */
public class TwoSum_04 {
    static void main() {

        /* method-2

        Approach: Sorting + Two Pointers
Sort the array.
Initialize two pointers:
left = 0 (first element)
right = n - 1 (last element)
Calculate sum = arr[left] + arr[right].
If sum equals the target, return the pair.
If sum is smaller, increment left.
If sum is greater, decrement right.



         */
  int arr[] = {1,4,45,6,10,8};
  int target = 16;
  int n = arr.length;
  int i=0, j=n-1;
  // sort
        Arrays.sort(arr);
  while(i<j){
      if(arr[i] + arr[j] == target) break;
      else if (arr[i]+arr[j] > target) j--;
      else if (arr[i]+arr[j] < target) i++;
  }
        System.out.println(arr[i] + "+" + arr[j] +"=" + target);
    }
}
