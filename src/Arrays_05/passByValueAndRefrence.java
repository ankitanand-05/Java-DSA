package Arrays_05;

public class passByValueAndRefrence {
    static void main() {


        /*
            pass by value and pass by refrence

            java is 100% pass by value except array and method
            generally primitive data types are pass by value


            public static int change(int x){
            x = 100;
            }

            psvm{
            int a = 5;
            sout(a);
            change(a);
            sout(a);

            # output :
               5
               5     ---> value does not chnages because int is primitive so it is pass by value not pass by refrence


  ______________________________________________________________________________________________

            public static int change(int[] x){
            arr[0] = 100;
            }

            psvm{
            int [] a = {2,3,5,6,8};
            sout{a[0]};
            change(a);
            sout(a[0]);
            }

            # output :
               2
               100     ----> value get changed , because array and method are pass by refrence


               INTERVIEW QUES WHY this happen :

               reason :
               Array and objects are the refrence is copied . Both refrences point to the same object, so modifying the object's contents is visible outside the method . Reassigning the refrence inside the method does not affect the caller .


        int a = 5;
        System.out.println(a);
        change(a);
        System.out.println(a);


        public static int change(int x){
            x = 100;
            return x;
        }



        */




    }
}
