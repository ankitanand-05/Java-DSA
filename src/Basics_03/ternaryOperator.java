package Basics_03;

import java.util.Scanner;

public class ternaryOperator {
    static void main() {
        /*
        Ternary Operator
A ternary operator is a shorthand way of writing an if-else statement. It is called ternary because it takes three operands.
syntax:
        condition ? expressionIfTrue : expressionIfFalse;

Example:  ? means if true
          : means otherwise (if false)
         */

        System.out.print("Enter the number:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
      //  (n%2 == 0)? "Even" : "odd";  ==> we can't directly write this because ternary operator returns a value, not an independent expression or statement .
        // We must use it's retirn value,like by assigning it to any variable or by printing it.

        System.out.println((n%2==0)?"Even" : "odd");

         //      or

        String result = (n%2==0)?"Even" : "odd";
        System.out.println(result);
    }
}
