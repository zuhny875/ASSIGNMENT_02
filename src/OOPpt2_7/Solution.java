package OOPpt2_7;

public class Solution {
    static class Programmer {
        private int salary = 1000;

        public int getSalary() {
            return salary;
        }

        public void setSalary(int salary) {
            if (salary > this.salary) {
                this.salary = salary;
            }
        }
    }
}
