package OOPpt2_13;

public class Solution {
    static class Hedgehog {

        public void eat(Apple apple) {
            System.out.println("The apple has been eaten!");
        }

        public static class Apple {
        }
    }

    public static void main(String[] args) {
        Hedgehog.Apple apple = new Hedgehog.Apple();
        Hedgehog hedgehog = new Hedgehog();
        hedgehog.eat(apple);
    }
}
