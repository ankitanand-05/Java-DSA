package ArraylistAndVector_06;
// Given a non-negative integer(without leading zeroes) represented as an array arr. Your task is to add 1 to the number (increment the number by 1). The digits are stored such that the most significant digit is at the starting index of the array.
// constrain :  0 <= arr[i] <=9
/*
Examples:
Input: arr[] = [5, 6, 7, 8]
Output: [5, 6, 7, 9]
Explanation: 5678 + 1 = 5679

Input: arr[] = [9, 9, 9]
Output: [1, 0, 0, 0]
Explanation: 999 + 1 = 1000

 */

import java.util.ArrayList;

import java.util.Collections;

public class AddingOne_02 {
    static void main() {

    // int arr [] = {4,7,3,9,6};
   int [] arr = {9,9,9}; // given array
        // as we know ki if number is 9 or 99 or 999 then array ka size will get increase  because 999+1 = 1000 so array will become [1,0,0,0]  then we have make the dynamic array , so use array list.
        int n = arr.length;
        ArrayList <Integer> ans = new ArrayList<>();
        int carry = 1; // add one krna hai tohh if 10 aaya after sum then carry 1 hoga
        for(int i =n-1; i>=0; i--){
            if(arr[i] + carry <=9){
                ans.add(arr[i]+carry);
                carry = 0;
            }
            else { // if (arr[i] + carry >9)
                ans.add(0);
                carry =1;
            }
        }
// if number is 999 then 000 aa jayega but 1 jo ki carry mein bacha hua hai wo nhi add hua hoga array mein so
        if(carry==1) ans.add(1);
        // as we known kii .add()  hamesa piche se element add krta hai array mein hence we have to reverse the array
        Collections.reverse(ans);
        System.out.println(ans);
    }
}
