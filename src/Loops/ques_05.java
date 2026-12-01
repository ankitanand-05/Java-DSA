package Loops;
// check given number is composite or not

import java.util.Scanner;
public class ques_05 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no:");
        int n = sc.nextInt();
        for(int i =2; i<=Math.sqrt(n);i++){
            if(n%i==0) {
                System.out.println("Composite number");
                break; // break ne loop toor diya
            }

        }
    }
}
