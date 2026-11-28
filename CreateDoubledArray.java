import java.util.Arrays;

public class CreateDoubledArray {
    public static void main(String[] args) {
        int[] a = { 2, 5, 8, 1, 9, 3};
        System.out.println("Array: " + (Arrays.toString(a)));
        for ( int i = 0; i<a.length; i++) {
            a[i] *= 2;
        }
        System.out.println("Doubled array: " + (Arrays.toString(a)));
    }
}
