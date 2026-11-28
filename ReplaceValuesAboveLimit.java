import java.util.Arrays;
import java.util.Scanner;
public class ReplaceValuesAboveLimit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = {9, 8, 10, 20, 1, 6, 0};
        System.out.println("Enter your limit: ");
        int limit = scanner.nextInt();
        for ( int i = 0; i < a.length; i ++ ) {
            if (a[i] > limit) {
                a[i] = limit;
                break;
            }
        }
        System.out.println("New array:" + (Arrays.toString(a)));

    }
}
