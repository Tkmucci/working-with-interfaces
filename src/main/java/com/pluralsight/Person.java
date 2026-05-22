package com.pluralsight;

public class Person implements Comparable<Person> {

    protected String firstName;
    protected String lastName;
    protected int age;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    @Override
    public int compareTo(Person otherPerson) {

        //first compare by last name
        int lastNameComparison = this.lastName.compareTo(otherPerson.lastName);

        if (lastNameComparison != 0) {
            return lastNameComparison;
        }

        //if last names are equal, compare by first name
        int firstNameComparison = this.firstName.compareTo(otherPerson.firstName);

        if (firstNameComparison != 0) {
            return firstNameComparison;
        }

        //if first and last names are equal, compare by age
        return Integer.compare(this.age, otherPerson.age);
    }

    // return comparison of first and last name as a formated string
    @Override
    public String toString() {
        return String.format("%s, %s (age %d)", lastName, firstName, age);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
