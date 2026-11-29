package Basics_01;

public class incrementDecrement_07{
    public static void main(String[] args) {
        int x =10;
        System.out.println(x);

        x++;
        System.out.println(x); // #11
        //         or
        ++x;
        System.out.println(x);  // # 11


        x--;
        System.out.println(x); // #10
        //        or
        --x;
        System.out.println(x);  // # 10

/*
  THEN WHAT IS THE DIFFEENCE BETWEEN x++ / ++x   or     x-- / --x
 when x++ or ++x   and print statement dono alag alag line mein hota hai then no diffeence
 but when it comes during print then diffferene hota hai \


 x = 10
 sout(x++)    -->   # 10    isme phle print hoga and then increament hoga so 10 print hua and then x = 11 ho gya aab
 sout(x)      --> # 11    since value is increased to 11 so this time 11 print hoga


 x = 10
sout(++x)   --> #11    phle increament and the print



 simillarly for x--  and --x


*/

/*
int x = 10;
int y = x++;

sout(y +" "+x);    # 10 11   not   # 11 10
reason :
int y = x++;    ---> it means x++ phle x then increament  so , y = x++   mein phle x ka use hua and then incre , so  phle y ko x ki value milegi and then x mein increament hoga y =10 hai and x mein incre hua so now x = 11 ho gya
y=10  and x = 11
hence output : # 10 11

int x = 10;
int y = ++x;

sout(y +" "+x);
output: # 11 11

 */


    }
}

