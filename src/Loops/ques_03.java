package Loops;

import java.util.Scanner;

//  Take 'n' as input from  user and print the following  sequences:  1 ,n, 2, n-1, 3, n-2, 4 .......
public class ques_03 {
    static void main() {
        System.out.print("Enter the no:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = n;
        for(int i = 1; i<=n/2; i++){
            System.out.println(i);
            System.out.println(m);
            m--;
        }

    }
}
