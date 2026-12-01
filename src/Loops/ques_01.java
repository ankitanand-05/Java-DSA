package Loops;

// print odd numbers divisible by 3

import java.util.Scanner;

public class ques_01 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no:");
        int n = sc.nextInt();
        for(int i =1;i<=n;i+=2){
            if(i%3==0) System.out.print(i + " ");
        }

    }
}
