package Arrays_05;
// sum of two element == target (check)
public class twoSum_03 {
    static void main() {
        int[] arr = {1,5,8,-3};
        int target = 2;
        for(int i =0;i<arr.length;i++){
          //  for(int j = 1; j<arr.length;j++){  prblm: 1st time i =0 and j=1 --> 1+5 check jo jyega but, when i = 1 hoga then again j =0 se start --> 5+1 again check hoga . But we want ki since 1+5, ho gya hai tohh 5+1 na ho for that use j = i+1;
                for(int j = i+1;j<arr.length;j++){
                if(arr[i]+arr[j] == target) {
                    System.out.println("Sum of "+arr[i] + " and " + arr[j]+" is 2 ");
                }
            }

        }

    }
}
