public class OddIndices {
    public static void main(String[] args) {
        int [] a = {10,20,30,40,50,60,70,80};
        int sum =0;
        for ( int i = 1; i < a.length; i += 2 ) {
            sum += a[i];
        }
        System.out.println("Sum: " + sum );

    }
}