package Basics_01;

public class typeCasting_06 {
    public static void main(String[] args) {
        // ASCII value
        // a = 97
        // A = 66
        // 0= 47

        char a = 'A';
        int x = a;
       // System.out.println(x); // implicit typecasting --> automatic type conversion

        char b ='B';
        int y = (int)b;   // explicit typecasting ---> programmer convert from one data type to another
      //  System.out.println(y);

    /* another way of typecasting

    char ch = 'P';
    to print the ascii value of 'P'

    method-1
    int z = (int)ch;
    sout(z);

    method -2  ==> by doing any mathematical operations
    sout(ch + 0); --> adding zero(0) to the character it will also give ascii value of 'P'  --> This is also typecasting

    sout(ch*ch)  => 80*80
    */

        char ch = '3';
        System.out.println(ch);  // output: 3 (because here 3 is a string), but we want ascii value then use any of above method

        int p = 78;
        char as = (char)p;
        System.out.println(as);
    }
}
