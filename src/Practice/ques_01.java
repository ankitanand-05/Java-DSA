package Practice;
import java.util.Scanner;

public class ques_01 {
        public static void main(String[] args) {
    /*      take positive input form user and print

            A- if no. is div by 5
            B- if no. is div by 3
            C- if no. is div by 5 & 3 both
            D- if no. is  not  div by 5 or 3
     */

            Scanner sc = new Scanner( System.in);
            System.out.print("Enter the number :");
            int n = sc.nextInt( );

//   if(n % 5 ==0) System.out.println("A");
//   else if(n%3 == 0 ) System.out.println("B");
//   else if(n%5 == 0 && n%3 == 0) System.out.println("C");
//   else System.out.println("D");

            // problem : if n is 15 it will print A but 15 is also divisibe by 3 therefore is should print C
            // for correct code we will change or condition priority
            // write 3rd condition in 1st

            if(n % 5 ==0 && n%3 == 0) System.out.println("C");
            else if(n%3 == 0 ) System.out.println("B");
            else if(n%5 == 0 ) System.out.println("A");
            else System.out.println("D");
            sc.close();


            // but iff want to ki condition same order mein check ho then add extra conditions
            //   if(n % 5 ==0 && n % 3 != 0) System.out.println("A");
            //   else if(n%3 == 0 && n%5 != 0) System.out.println("B");
            //   else if(n%5 == 0 && n%3 == 0) System.out.println("C");
            //  else System.out.println("D");


        }
    }

