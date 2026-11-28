public class CheckTwoArraysPositionByPosition {
    public static void main(String[] args){
        int[] a = { 2, 8, 9, 1, 0, 3} ;
        int[] b = { 10, 8, 9, 5, 7, 3};
        int count = 0;
        for(int i = 0; i<a.length; i++) {
            if (a[i] == b[i]) {
                count++;
            }
        }
        System.out.println("Matches: " + count);

    }
}
