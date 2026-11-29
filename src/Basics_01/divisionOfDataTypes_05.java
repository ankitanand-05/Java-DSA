package Basics_01;

public class divisionOfDataTypes_05 {
    public static void main(String[] args) {
        double x = 5/2;       // 2.0 not 2.5   reason --> 5/2 ki value of ek double wala dabba jska name x hai usme de do, so 5/2 int/int = int value hoga (2) hence 2 aayega but since store double mein krna hai isliye 2.0 store ho jayega

        double y = 5.0/2.0;   // 2.5

        // 5.0/2 = 2.5  --> so koi ek bhi double hua tohh answer double aayega
        // 5 / 2.0 = 2.5

       // NOTE: always answer will be in big data type

        // NOTE: when we have to do some calculations jisme answer ka chances hai ki decimal mein aayega then uss time always keep atleast 1 number in double
        /*
        Example:  While calculating simple interest , we know kii answer double mein aa skta hai

       int p = 200, r = 5, t= 3;
       double  SI= p*r*t/100   ==> 30.0 (correct hai)

       but when int p = 234, r=5, t= 3;
       double SI = p*r*t/100   ==>35.0(wrong), correct is 35.1

Hence we will make any one input as double 234.0  or 5.0  or 3.0 or 100.0

Si = p*r*t/100.0
         */

        System.out.println(x);
        System.out.println(y);

      int  p = 234, r=5, t= 3;
        double SI = p*r*t/100.0;
        System.out.println(SI);
    }
}
