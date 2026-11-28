public class SumEachRow {
    public static void main(String[] args) {
        int[][] a = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        for (int i = 0; i < a.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < a.length; j++) {
                rowSum += a[i][j];
            }
            System.out.println("Row sum " + (i+1) + " = " + rowSum);
        }
    }
}