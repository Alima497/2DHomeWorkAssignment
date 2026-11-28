import java.util.Scanner;
public class FindTheFirstMatchingValue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in) ;
    int[] a = {1,2,3,4,5,6,7,8};
        System.out.println("Enter your value: ");
        int value = scanner.nextInt();
        int foundIndex = -1;
        for ( int i = 0; i < a.length; i ++ ) {
            if ( a[i] == value) {
                foundIndex = i;
                break;
            }
        }
        if ( foundIndex != -1) {
            System.out.println("Index: "+ foundIndex) ;
        } else {
            System.out.println("Not found");
        }

    }
}
