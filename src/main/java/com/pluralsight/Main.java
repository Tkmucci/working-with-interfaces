package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Person> myFamily = new ArrayList<>();

        myFamily.add(new Person("Lil", "Bro", 20));
        myFamily.add(new Person("Lovely", "Mother", 45));
        myFamily.add(new Person("Best", "Dad", 50));
        myFamily.add(new Person("Lil", "Cousin", 19));
        myFamily.add(new Person("Me", "Myself", 23));

        Collections.sort(myFamily);

    }

}
