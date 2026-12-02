package Loops;
// Sum of number & its reverse (ex: 1463 --> reverse is 3641 its sum (1463+3641))
import java.util.Scanner;
public class ques_10 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter he no:");
        int n = sc.nextInt();
        int original = n;
        if(n==0) System.out.println("sum of number and its reverse is 0");
        else{
            int reverse = 0;
            while(n!=0){
                int r = n%10;
                reverse = reverse*10 + r;
                n = n/10;
            }
            System.out.println("Sum of no. and its reverse is " + (original+reverse));
        }
    }
}
