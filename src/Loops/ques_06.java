package Loops;
// check given number is prime or not
import java.util.Scanner;

public class ques_06 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no:");
        int n = sc.nextInt();
        boolean flag = true; // true means prime
        for(int i =2; i<=Math.sqrt(n);i++){
            if(n%i==0) {
                flag = false;
                break;
               }
            }
//    if(flag==true) System.out.println("Prime");
//    else System.out.println("Composite");
    // NOTE:  Abhi ye code pura correct nhi hai because when n =1, it won't print anything simillarly for -ve numbers alsi,so

      if(n<=1) System.out.println("Neither prime nor composite");
      else if(flag==true) System.out.println("Prime");
      else System.out.println("Composite");
        }
    }


