package Loops;

import java.util.Scanner;

// Ap :  2,5,8,11,14 .........upto n terms
public class ques_02 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no:");
        int n = sc.nextInt();
        int a = 2, d = 3;
     //    for(int i = 1;i <= n ; i++) -->  wrong because we have print n terms not upto n
        // nth term ==>  a +(n-1)d  ==> 2 + (n-1)3 = 3n-1
        for (int i = 1 ; i<= n ; i++){
            System.out.print(a +" ");
            a += d;
        }

    }

}
