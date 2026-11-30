package Practice;
// Take 3 +ve integer input & print the greatest of them

import java.util.Scanner;

public class ques_03 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st no.");
        int a = sc.nextInt();
        System.out.print("Enter 2nd no.");
        int b = sc.nextInt();
        System.out.print("Enter 3rd no.");
        int c = sc.nextInt();

// method-1   Glti krwane wala

//        if(a>b && a>c) System.out.println(a);
//        if(b>a && b>c) System.out.println(b);
//        if(c>b && c>a) System.out.println(c);   PROBLEM:  when any 2 or all 3 number are same

     //    method -2

//        if(a>=b && a>=c) System.out.println(a);
//        if(b>=a && b>=c) System.out.println(b);
//        if(c>=b && c>=a) System.out.println(c);   PRBLM: This will give 2 output when 2 no. is same and the 3rd one is small .  Ex: 4,4,2 => then output will be 4  4  (two time because 1st and  2nd if both are correct) , so instead of
//        if we will use else if


        // method-3

        if(a>=b && a>=c) System.out.println(a);
        else if(b>=a && b>=c) System.out.println(b);
        else System.out.println(c);

        // method-4

        //    if(a>b && a>c) System.out.println(a);
        //   else if(b>a && b>c) System.out.println(b);
        //    else (c>b && c>a) System.out.println(c);

        //method-5   using nested if
        /*
        if(a>=b){  // tabhi chalega whn a

      }
         */
    }
}
