import java.util.Arrays;
import java.util.Scanner;
public class FindNumberOfPassingScores {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in) ;
        int count = 0;
        int [] a = new int[6];
        System.out.println("Enter 6 integers from 0-100: ");
        for ( int i = 0; i < a.length; i ++ ) {
            System.out.println("Integer " + (i + 1) + " : ");
            a[i] = scanner.nextInt();
            if ( a[i] >= 60) {
                count++;
            }
        }
        System.out.println("Array: " + (Arrays.toString(a)));
        System.out.println("Passed: " + count);
        }
    }

