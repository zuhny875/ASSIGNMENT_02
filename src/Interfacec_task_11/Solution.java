package Interfacec_task_11;

public class Solution {
    public static void main(String[] args) {
    }

    public interface Movable {
        void move();
    }

    public interface Edible {
        void beEaten();
    }

    public interface Eat {
        void eat();
    }

    public class Cat implements Movable, Eat, Edible {
        public void move() {}
        public void eat() {}
        public void beEaten() {}
    }

    public class Dog implements Movable, Eat {
        public void move() {}
        public void eat() {}
    }

    public class Mouse implements Movable, Edible {
        public void move() {}
        public void beEaten() {}
    }
}
