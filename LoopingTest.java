import java.util.ArrayList;

public class LoopingTest {
    public static void main(String[] args) {
        //a
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        //b
        ArrayList<Integer> array1 = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            array1.add(i);
        }
        for (int i = 0; i < array1.size(); i++) {
            System.out.print(array1.get(i));
            if (i < array1.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        
        //c
        for (int i = array1.size() - 1; i >= 0; i--) {
            System.out.print(array1.get(i));
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        //d
        ArrayList<Integer> array2 = new ArrayList<>();
        for (int i = 5; i <= 45; i+=5) {
            array2.add(i);
        }
        for (int i = 0; i < array2.size(); i++) {
            System.out.print(array2.get(i));
            if (i < array2.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
