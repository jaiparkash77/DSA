import java.util.Arrays;
import java.util.Scanner;

public class MultidimensionArray {
    static void main() {
        /*
            1 2 3
            4 5 6
            7 8 9
         */
//        Continuous memory allocation

        int[][] multiArr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] arr2d = new int[3][]; // column size is not mandatory

//        Internal working of 2D array
        int[][] multiArr2 = {
                {1, 2, 3},
                {4, 5},
                {6, 7, 8, 9}
        };

        for (int row = 0; row < multiArr2.length; row++) {
            for (int col = 0; col < multiArr2[row].length; col++) {
                System.out.print(multiArr2[row][col] + " ");
            }
            System.out.println();
        }
        
//        Input 2D array
        Scanner in = new Scanner(System.in);
        int[][] arr = new int[3][2];
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                arr[row][col] = in.nextInt();
            }
        }

//        Output
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }

// Enhanced for loop output
        for (int[] a: arr) {
            System.out.println(Arrays.toString(a));
        }
    }
}
