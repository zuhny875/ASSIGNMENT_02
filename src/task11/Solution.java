package task11;

public class Solution {
    public static void printSqrt(int[] array) {
        for (int element : array) {
            double sqrt = Math.sqrt(element);
            System.out.println("The square root of the number " + element + " is " + sqrt);
        }
    }
}
