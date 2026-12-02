package Loops;

import java.util.Scanner;

// count digits of a number
public class ques_07 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no:");
        int n = sc.nextInt();
        int count = 0;

         /* while(n >0){
        int r = n % 10;
        int a = n / 10 ;

        if(r>0) {
         count++ ;
        }
      n = a;
    }

    problem:  when we enter -ve number output will be zero
    ex: n = -35
    output should be 2 , but it will show 0 because in condition we have used n>0
      */

 /*
   while(n != 0){
        n = n/10;
        count++;
    }
    problem : ess mein bhi ek dikkat hai when n = 0
    when n = 0 , it should show 1 but according out code it will show 0
    hence we have to add a base case
        */

        if(n == 0){
            System.out.println("1");
        } else{
            while(n != 0){
                count++;
                n = n/10;
            }
            System.out.println(count);
        }
    }
}
