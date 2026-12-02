package Loops;
import java.util.Scanner;
// Reverse of a number

public class ques_09 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no:");
        int n = sc.nextInt();
       int reverse = 0;
       if(n==0) System.out.println("Reverse no. is 0");
       else {
           while(n!=0){
            int r = n%10;
            reverse = reverse*10 + r;
              n = n/10;
           }
           System.out.println("Reverse is " + reverse);
       }
    }
}
