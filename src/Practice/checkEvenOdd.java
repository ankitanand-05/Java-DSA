package Practice;

import java.util.Scanner;

public class checkEvenOdd {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.");
        int x = sc.nextInt();
        if(x % 2 == 0)
            System.out.println("Even");
        else System.out.println("Odd");
    }
}
