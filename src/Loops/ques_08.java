package Loops;
import java.util.Scanner;

// print the sum of digits
public class ques_08 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no:");
        int n = sc.nextInt();
        int sum = 0;
        if (n == 0) System.out.println("Sum of digit is 0");
        else {
            while (n != 0) {
                int r = n % 10;
                sum += r;
                n = n / 10;
            }
          //  System.out.println("Sum of digits " + sum);
            // Error in case of -ve number . Ex: -123 => sum should be 6, but as per above code it will give -6
            // problem for -ve number ex -12   it will show sum -3   which is not correct
            // -12 % 10  give -2  and then again -1 % 10 give  -1   so sum -2 + -1 =-3
            // so to correct this ine method is to make the numbe positive of use if else

            if(sum>=0) System.out.println("Sum is " + sum);
            else{
                System.out.println("Sum is "+(-sum));
            }
        }
    }
}