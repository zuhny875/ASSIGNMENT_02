package task7;

public class Solution {
    static void signIn(String username) {
        if (username.equals("user")) {
            return;
        }

        System.out.println("Welcome " + username);
        System.out.println("Missed you very much, " + username);
    }
}
