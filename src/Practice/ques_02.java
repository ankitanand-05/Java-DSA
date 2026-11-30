package Practice;

import java.util.Scanner;
// Take x & y coordinate inputs and check where it lies, 1st,2nd,3rd or 4th quadrant , on x-axis, y axis or at origin
public class ques_02 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter x coordinate:");
        int x = sc.nextInt();
        System.out.println("Enter y coordinate:");
        int y = sc.nextInt();
         // if(x>0 && y==0) System.out.println("x axis"); wrong because when x is -ve and y is 0, then also it is on x axis;
        if(y==0 && x!=0) System.out.println("x axis");
        else if(x == 0 && y!= 0) System.out.println("y axis");
        else if(x==0 && y ==0) System.out.println("origin");
        else if(x>0 && y>0) System.out.println("1st quadrant");
        else if(x<0 && y>0) System.out.println("2nd quadrant");
        else if(x<0 && y<0) System.out.println("3rd quadrant");
        else System.out.println("4th quadrant");
    }
}
