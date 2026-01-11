package Interface_task_16;

import java.awt.Color;

public class Solution {
    public static void main(String[] args) throws Exception {
    }

    public interface Animal {
        Color getColor();
        Integer getAge();
    }

    public static class Fox implements Animal {
        public String getName() {
            return "Fox";
        }

        public Color getColor() {
            return null;
        }

        public Integer getAge() {
            return null;
        }
    }
}
