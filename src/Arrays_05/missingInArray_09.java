package Arrays_05;
// missing an array means we have an array containg n-1 elements from 1 to n , and one number is missing we have to find that missing number.
public class missingInArray_09 {
    static void main() {
        int [] arr = {2,5,3,6,1,7};
        // we have to find the missing number
        /*
        number from 1 to n
        step1- so take the sum of all n numbers.(sum of 1st n = n * n+1  / 2   here (1 to array length + 1) => ( 1 to 7)  7 * 8 /2 = 28

       step2- take sum of elements of array (2+5+3+6+1+7 = 24)
       step3- take difference, you will get the missing one  (28-24 = 4)  . So 4 is the missing one

         */
        int n = arr.length + 1;
       // int sum = n*(n+1) / 2;  // when we have very large array that time this int may not store that sum, so change it into long
        long sum =  n*(n+1) / 2;
        long arraySum = 0;
        for(int e : arr){
            arraySum += e;
        }
        System.out.println(sum - arraySum);
    }
}
