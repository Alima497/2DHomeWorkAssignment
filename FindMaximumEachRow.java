public class FindMaximumEachRow {
    public static void main(String[] args) {
        int[][] a = {
                {4, 9, 10},
                {20, -30, 5},
                {-15, 8, 2}
        };
        for (int i = 0; i < a.length; i++) {
            int max = a[i][0];
            for (int j = 0; j < a.length; j++) {
                if (a[i][j] > max) {
                    max = a[i][j];
                }
            }

            System.out.println("Maximum of " + (i + 1) + " row = " + max);

        }
    }
}