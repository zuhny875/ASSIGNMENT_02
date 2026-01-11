package OOPpt2_12;

public class Solution {
    static class Market {
        private static boolean hasEggs = true;

        public static void makePurchases(boolean hasEggs) {
            if (hasEggs) {
                System.out.println("Bought 10 loaves");
            } else {
                System.out.println("Bought 1 loaf");
            }
        }
    }
}
