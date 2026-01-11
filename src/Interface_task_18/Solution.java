package Interface_task_18;

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        List<Person> plot = new ArrayList<Person>();
        plot.add(new Person("Repka", "Repka"));
        plot.add(new Person("Dedka", "Dedku"));
        plot.add(new Person("Babka", "Babka"));
        plot.add(new Person("Granddaughter", "Granddaughter"));
        RepkaStory.tell(plot);
    }
}

interface RepkaItem {
    String getNamePadezh();
}

class Person implements RepkaItem {
    private String name;
    private String namePadezh;

    public Person(String name, String namePadezh) {
        this.name = name;
        this.namePadezh = namePadezh;
    }

    public String getName() {
        return name;
    }

    public String getNamePadezh() {
        return namePadezh;
    }

    public void pull(Person person) {
        System.out.println(this.name + " for " + person.getNamePadezh());
    }
}

class RepkaStory {
    static void tell(List<Person> items) {
        for (int i = items.size() - 1; i > 0; i--) {
            items.get(i).pull(items.get(i - 1));
        }
    }
}
