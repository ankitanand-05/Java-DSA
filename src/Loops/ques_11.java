package Loops;

import java.util.Scanner;

// factorial of a number
public class ques_11 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no:");
        int n = sc.nextInt();
        int fact = 1;
        if(n==0) System.out.println("Factorial is 1");
        else if (n<0) System.out.println("Enter valid number");
           else {
               for(int i =1 ;i<=n;i++){
                fact *= i;
            }
            System.out.println("Factorial is " + fact);
        }
    }
}
