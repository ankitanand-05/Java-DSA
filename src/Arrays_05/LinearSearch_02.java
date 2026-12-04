package Arrays_05;

//  order of revesion ==>  ArrayBasics_01 --> passByValue --> shallowcopy --> passingArray  -->  sortArrayBuiltIn  --> ques_01

// serach a given number is present n array or not
public class LinearSearch_02 {
    static void main() {
        int[] arr = {1,45,4,9,0,65,-43,92};
        int target = 9;
//        boolean flag = true; // true means not exist
//        for(int i =0 ; i<arr.length;i++){
//            if(arr[i] == target) {
//                flag = false;
//                break;
//            }
//        }
//        if(flag == true) System.out.println("Target missing");
//        else System.out.println("Target  exist");
//
        // check and print the 1st index of target using only one variable


        int found = -1;  // -1 means target element array mein nhi hai
        for(int i = 0; i<arr.length; i++){
            if(target == arr[i]){
                found = i;
                break;
            }
        }
        if(found!= -1) System.out.println("Target exist in array at index "+ found);
        else System.out.println("Target is missing");

    }
}
