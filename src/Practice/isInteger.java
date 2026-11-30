package Practice;

import java.util.Scanner;

// If input is real number check if it integer or not

/*
for not integer num - int(num) > 0   hona chahiye
for ex: if input is 76.87 then num = 76.87
int(76.87) = 76
so num - int(num)   --->   76.87-76 == 0   --> false so num is not an integer

num= 94     int(94) = 94
94-94 == 0    --> so num is integer
*/


public class isInteger {
    public static void main(String [] args){
        Scanner sr = new Scanner(System.in);
        System.out.print("Enter the real number :");
        double num = sr.nextDouble();
        int x = (int)num;
        if(num - x ==0){ // or(num - int(num) == 0 )or ( num == int(num))
            System.out.println("It is integer");
        } else System.out.println("It is not integer");
        sr.close();
    }
}
