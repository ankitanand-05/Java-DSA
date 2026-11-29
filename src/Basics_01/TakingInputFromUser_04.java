package Basics_01;
import java.util.Scanner;

public class TakingInputFromUser_04 {
        public static void main(String[] args) {

        //     Scanner sc  = new Scanner(System.in);
            // used for taking input
        //    System.out.print("Enter the no. :");
        //     double r = sc.nextDouble();
        //     System.out.println("you entered :" +r);
// /*

//        HOW TO TAKE INPUT

// For that we have to import java.util.Scanner ; --> cap letter ka special dhyan rakho
// Scanner any_name (sc is used in above program)
//    Scanner ankit = new Scanner(System.in);

//      FOR INTEGER
//  int num = ankit.nextInt();
//  sout(num);


//  common Scanner methods are

//      Method                   Reads

//      nextInt()               integer
//     nextLong()              long integer
//     nextFloat()             float
//     nextDouble()            double
//     next()                  one word
//     nextLine()             Entire line
//     nextBoolean()          boolean(true/false)
//     next().charAt()         single character



//     FOR STRING AS INPUT

// Scanner string = new Scanner(System.in);
// sout("enter your name")
// String name = string.nextLine();
// sout("Name is " + name)

//  */

//  Scanner sc = new Scanner(System.in);
//  System.out.println("enter your name");
//  String name= sc.nextLine();
//  System.out.println("name is" + name);
//  sc.close();



        Scanner a = new Scanner(System.in);
//            System.out.print("enter principle value :");
//            double p = a.nextDouble();
//            System.out.println("enter principle value :");
//            double r = a.nextDouble();
//            System.out.print("enter principle value :\n");
//            int t = a.nextInt();
//
//            double SI = (p*r*t)/100 ;

//            System.out.println("Simple Interest is : " + SI);
            a.close();


/*   MODULUS OPERATOR

it gives remainder
5 % 2 = 1;
2 % 5 = 2;    NOTE: a%b = a (if a<b)

37 % 5 = 2;
5 % 37 = 5;

A % (-B) = A % B  ---> both are equal
5 % (-2) = 5 % 2 = 1;

(-A) % B =  -(A % B)  NOTE: Because java keep the sign of the remainder the same as the dividend(1st no.)
(-5) % 2 = -1

(-5) % (-2) = ?
(-5) % (-2 )  =  (-5) % 2 = -(5 % 2) = -1;

*/
        }
    }
