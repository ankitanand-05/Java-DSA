package Practice;

import java.util.Scanner;

public class absoluteValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.");
        int x = sc.nextInt();
//        if(x>=0) System.out.println(x);
//        else System.out.println(-x);

        // Interview question:  here we have to used 2 print statements to print the output, 1 in if and 2nd in else. How will u do it by using only 1 print statement .

        if(x<0) x = -x;
        System.out.println(x);
    }
}
