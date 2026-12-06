package ArraylistAndVector_06;

import java.util.ArrayList;
public class ArrayListJavaBasics_01 {
    static void main() {
        /*
        ArrayList in Java

An ArrayList is a class in Java that is used to store multiple values in a single variable. It is part of the Java Collections Framework.

It is similar to an array, but the main difference is that an ArrayList can grow or shrink dynamically(automatically), whereas a normal array has a fixed size.

Why is ArrayList required?
Consider a real-world example.
Suppose you are developing a shopping application.

To use ArrayList: we have to import it   import java.util.ArrayList;

Initially, a customer adds 2 products to their cart.
Later, they add 3 more products.
Then they remove 1 product.
The number of products keeps changing.
Using a fixed-size array makes this difficult.
ArrayList makes it easier because:

You don't need to define the size in advance.
You can add new elements whenever required.
You can remove elements whenever required.
You can access elements using their index.
You can easily manage a collection of data.

In simple words: ArrayList is required when we want to store multiple elements and the number of elements may change during program execution.

Syntax of ArrayList:
     ArrayList<DataType> ArraylistName = new ArrayList<>();  // created an empty array list

Ex:    ArrayList<Integer> numbers = new ArrayList<>();  Note: not int , Integer

    ArrayList<Integer> numbers = new ArrayList<>();
    ArrayList<String> names = new ArrayList<>();
    ArrayList<Double> prices = new ArrayList<>();
    ArrayList<Character> ch = new ArrayList<>();

  Important ArrayList methods


Method         purpose                                 Example
add()     add an element                        numbers.add(5)
get()     gets an element                      numbers.get(0)  --> print the element at 0 index
set()     updates an element                   numbers.set(0,12)   --> for updating the elements of array list
remove(index no.)   removes an elements                numbers.remove(0)   --> remove the element from 0th index
size()     returns the number of elements      numbers.size()   --> not numbers.length  and bracket bhi hota hai yaha pr
contains()   checks whether elements exist     numbers.contains(6)
isEmpty()    checks whether list is empty
clear()     removes all elements
clone()         to copy

Note:  to reverse method 1 : swapping jaise array mein krte the
       method 2 :   Collections.reverse(numbers)  , but to use this we have to import Collections   -->  java.util.Collections



How to print the array list?
In array we have to use the loop to print the array, but here directly we can print the array
     System.out.println(numbers);  -->  yee directly array list print krke dega.
  How does it works internally  --> yaha bhi internally loop hi chalta hai .  For more explain ask Ai

Example:
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        // Adding elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println(numbers);

        // Accessing elements
        System.out.println(numbers.get(1));

        // Updating elements
        numbers.set(1, 25);

        System.out.println(numbers);

        // Removing elements
        numbers.remove(2);

        System.out.println(numbers);

        // Finding size
        System.out.println(numbers.size());

        // Checking element
        System.out.println(numbers.contains(10));

        // Checking empty
        System.out.println(numbers.isEmpty());
    }
}
    output:   [10, 20, 30, 40]
                20
                [10, 25, 30, 40]
                [10, 25, 40]
                3
                true
                false

  How to iterate or print  through an ArrayList?

method 1:  System.out.println(numbers)  // not traversing the array by ourselves

Method 2: Using for loop
for (int i = 0; i < names.size(); i++) {
    System.out.println(names.get(i));  // note: not arr[i] .get() is used
}

Method 3: Using enhanced for loop
for (String name : names) {
    System.out.println(name);
}

Method 4: Using forEach()
names.forEach(name -> System.out.println(name));

How to add elements in array list ?

numbers.add(5)   -->   yee tohh last mein 5 ko add kr dega
if we want to add 25 at 3rd index, if phle se 3rd pr 14 hai
  numbers.set(3) = 25; // yee to 14 ko over write krne 25 kr dega
  but we want to insert at 3rd index , for that

  numbers.add(3,25);  --> 3rd index pr 25 aayega and then 14 will shift to 4th index and so on ......

NOTE:  while removing the last element we frequently do numbers.remove(n-1)  -->   but yaha dhyan rakna ki int n = numbers.size()   ke baad agr tmne koi elements add or delete tohh nhi kiya hai na , because uss se size will get changed and then .remove(n-1) se koi or element remove ho jayega.





Advantages of ArrayList
Dynamic size: Automatically grows and shrinks as elements are added or removed.
Easy insertion: You can add elements using add().
Easy deletion: You can remove elements using remove().
Random access: You can access an element directly using its index.
Built-in methods: Provides useful methods such as get(), set(), contains() and size().
Generics support: You can specify what type of data the ArrayList should store.
Maintains insertion order: Elements remain in the order in which they were added.

Disadvantages of ArrayList
Slower insertion and deletion in the middle: Elements may need to be shifted.
Memory overhead: It may use more memory than a basic array.
Cannot store primitive types directly: It uses wrapper classes like Integer instead of int.
Not synchronized: Multiple threads modifying an ArrayList simultaneously can cause problems without proper synchronization.

How does ArrayList work internally?

Initially, an ArrayList is empty
When you add elements, they are stored in that array.
When the internal capacity is insufficient, a larger array is created.
Existing elements are copied into the new array.
New elements are then added.
--> In Java's standard implementation, the capacity typically grows by approximately 50% when expansion is needed.

Important interview questions:

What is ArrayList in Java?
Why do we use ArrayList instead of arrays?
Is ArrayList dynamically sized?
Can ArrayList store duplicate elements?  --> yes
Can ArrayList store null values?   --> yes  =>  list.add(null);
Does ArrayList maintain insertion order?
What is the difference between size() and length?
What happens internally when an ArrayList becomes full?
Is ArrayList thread-safe?
What is the difference between ArrayList and LinkedList?


         */


   ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(0);
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);

        int i = 0;
        int j = numbers.size() -1;
        while(i<j){
            int temp = numbers.get(i);
//            numbers.set(i) = numbers.get(j);
//            numbers.set(j) = temp;   --> wrong
            numbers.set(i, numbers.get(j));
            numbers.set(j,temp);
            i++;
            j--;
        }
        System.out.println(numbers);
    }
}
