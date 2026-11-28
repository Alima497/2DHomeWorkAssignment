public class CalculateShoppingTotal {
    public static void main(String [] args) {
        int [] a = {20, 100, 50, 10, 30};
        int sum = 0;
        for (  int num :  a) {
            sum += num;
        }
        double average = (double) sum / a.length;
        System.out.println("Total: " + sum);
        System.out.println("Average price - " + average);


    }

}


