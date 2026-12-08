import java.util.Scanner;
import java.util.Arrays;

public class Array {
    static void main() {
        //    What is an array - Collection of similar data type
        //    Syntax - datatype[] variable_name = new datatype[size];

        //    Q. Store 5 roll numbers
        //    int[] rollNumbers = new int[5];
        //    OR
        //    int[] rolllNumbers2 = {23, 24, 55, 13, 9};

        //    Breakdown of array
        int[] rollNumber; // declaration of an array. rollNumber is getting defined in the stack.
        rollNumber = new int[5]; // initialization: actually here object is being created in the memory (heap)
        // Note: the new keyword is used to create an object
        // default value for integer = [0,0,0,0,0]
        System.out.println(rollNumber[0]);

        String[] name = new String[4];
        System.out.println(name[0]);
        // default value for string = [null, null, null, null]

        // null value can be assigned to non-primitive data type, we can't assign to primitive like integer
        String str = null;
//        int num = null; //Not assignable

        // Note: Primitive data are stored in the stack memory and non-primitive data are stored in the heap memory.

        // Input data in an array
        Scanner sc = new Scanner(System.in);
//        Array of primitives
        int[] arr = new int[5];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        // Enhanced way of writing for loop iterating over array.
        for (int j : arr) {
            System.out.print(j + " ");
        }

//        One more way to print array
        System.out.println(Arrays.toString(arr));

//        System.out.println(arr[6]); // Index out of bound error

    }
}
