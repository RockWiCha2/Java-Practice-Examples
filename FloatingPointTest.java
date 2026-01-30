/* Write an application FloatingPointTest in which you:
(a) Assign a float variable the value 1.36f and a double variable the value 1.36. Output the
result of performing the equivalence operator on the two values.
(b) Assign a float variable the value 0.1f and add he value 0.6f to it. Output the result.
(c) Store the value 1 / 49 in a float variable and output the result of multiplying by 49. Repeat
using a double variable.
Are the results what you expected? */
public class FloatingPointTest {
    public static void main(String[] args) {
        //a
        float f = 1.36f;
        double d = 1.36;
        System.out.println(f == d);

        //b
        float fb = 0.1f;
        System.out.println(fb + 0.6f);

        //c
        float fc = 1/49;
        System.out.println(fc * 49);

        double dc = 1/49;
        System.out.println(dc * 49);
    }
}
