package Methods_04;

import java.util.Scanner;

public class permutationAndCombination {
    public static int factorial(int a) {
        int fact = 1;
        for (int i = 1; i <= a; i++) {
            fact *= i;
        }
        return fact;
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
     System.out.print("Enter the numbers:");
        int n = sc.nextInt();
        int r = sc.nextInt();
        if (n < 0 || r < 0) System.out.println("-ve number and not valid");
        else {
            int nCr = factorial(n) * factorial(r) / factorial(n - r);
            System.out.println("nCr = "+nCr);

            int nPr = factorial(n)/factorial(n-r);
            System.out.println("nPr = "+nPr);
        }
    }
}
