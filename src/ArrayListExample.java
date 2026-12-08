import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    static void main() {
//        Syntax
        ArrayList<Integer> list = new ArrayList<>(10);

//        Add data
        list.add(10);
        list.add(110);
        list.add(20);
        list.add(1340);
        list.add(1340);
        list.add(10234);
        list.add(1023);
        list.add(10);
        list.add(105);
        list.add(10745);
        list.add(1086);
        list.add(10678);
        list.add(1098);

        System.out.println(list);
//        Update
        list.set(0, 22);
//        Remove
        list.remove(3);
        System.out.println(list);
        System.out.println(list.contains(20));

//        Input data in the array list
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> list2 = new ArrayList<Integer>();
        for (int i = 0; i < 5; i++) {
            list2.add(in.nextInt());
        }
        System.out.println(list2);
//        OR get the data using index
        for (int i = 0; i < 5; i++) {
            System.out.print(list2.get(i) + " ");
        }

    }
}
