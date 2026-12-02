package Methods_04;

public class builtInFun {
    static void main() {
        /*
         MATHS WALE

       1. Math.sqrt()     --- for square root
       2. Math.cbrt()     --- for cube root         sout(Math.cbrt(27))   ==> 3.0
        NOTE : all value are get in double
        so hm double mein hi store krnge
        double n = Math.sqrt(25)     sout(n)  ==> #output:    5.0
       3. Math.abs() ----- give absolute value
       4. Math.pow()   --->  for power
         ex:  Math.pow(2,3)   # 8.0

       5. Math.min(a,b)    ---  In java we can compare only among 2 number
       6. Math.max(a,b)
       7. Math.floor()      --->  floor:  give greatest integer function =>  greatest  integer less than or equal to a given number
                                   [3.45]  --> nearest 3   so   [3.45] = 3.0
                                    [-3.45]  --- nearest smallest is -4.0

        8. Math.ceil()    --- give ceiling of any value
          ex: Math.ceil(5.002)    --> 6.0
            Math.ceil(-3.45)      --> -3.0
            Math.floor(-4.6)      --> -5.0
        9. Math.random()   ---> random value   0.0 <= math.random()  < 1.0    ==>  [0 , 1)  ---> one never return
    */
        System.out.println(Math.floor(-4.6));
        System.out.println(Math.ceil(-3.6));
    }
}
