
//ArrayList
import java.util.*;

public class tutorial91 {
    public static void main(String[] args) {
        ArrayList<Integer> l2 = new ArrayList<>(5);
        l2.add(23);
        l2.add(34);
        l2.add(12);
        l2.add(45);
        l2.add(55);

        int x;
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number which you want to find: ");
            x=sc.nextInt();
        }
        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(6);
        l1.add(2);
        l1.add(3);
        l1.add(5);
        l1.add(7);
        l1.add(0, 7);
        // l1.addAll(l2);
        System.out.println(l1.contains(x));
        // l1.clear();//clear all the values in the list
        // you can also use for each loop to display the elements in the list
        // for (Integer integer : l1) {
        // System.out.println(integer);
        // }

        // Another method to display list
        // for (int i = 0; i < l1.size(); i++) {
        //     System.out.println(l1.get(i));
        // }

    }
}
