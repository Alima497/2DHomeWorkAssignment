 import java.util.Scanner;
public class CountMultiplesOf3 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in) ;
            int count = 0;
            int [] a = new int[10];
            System.out.println("Enter 10 integers: ");
            for ( int i = 0; i < a.length; i ++ ) {
                System.out.println("Integer "+ (i+1) +" : ");
                a[i]=scanner.nextInt();
                if ( a[i] % 3 == 0) {
                    count++;
                }
            }
            System.out.println("Count of integers divisible by 3: "+count);
            scanner.close();

        }
    }

