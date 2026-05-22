package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Person> myFamily = new ArrayList<>();

        myFamily.add(new Person("Elizabeth", "Windsor", 90));
        myFamily.add(new Person("Charles", "Mountbatten", 79));
        myFamily.add(new Person("David", "Livingstone", 88));
        myFamily.add(new Person("Cecil", "Rhodes", 69));
        myFamily.add(new Person("Wilheim", "De Beers", 73));
        myFamily.add(new Person("Harry", "Mountbatten", 73));

        Collections.sort(myFamily);
        System.out.println(myFamily);

    }

}
