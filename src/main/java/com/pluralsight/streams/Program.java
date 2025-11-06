package com.pluralsight.streams;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        people.add(new Person("Ava", "Smith", 31));
        people.add(new Person("Liam", "Johnson", 12));
        people.add(new Person("Noah", "Brown", 15));
        people.add(new Person("Emma", "Davis", 19));
        people.add(new Person("Olivia", "Miller", 25));
        people.add(new Person("Ethan", "Wilson", 67));
        people.add(new Person("Sophia", "Moore", 56));
        people.add(new Person("Lucas", "Taylor", 72));
        people.add(new Person("Mia", "Anderson", 6));
        people.add(new Person("James", "Thomas", 98));

        System.out.println("Search for a person (first or last name):");
        String input = scanner.nextLine();

        List<Person> searchList = people.stream()
                .filter(person -> input.equalsIgnoreCase(person.getFirstName()) || input.equalsIgnoreCase(person.getLastName()))
                .toList();

        if (searchList != null){
            for (Person person: searchList){
                System.out.println(person);
            }
        } else {
            System.out.println("No matches found");
        }


        double averageAge = people.stream()
                .mapToInt(Person::getAge)
                .average().orElse(0);
        System.out.println("Average age: " + averageAge);




        people = people.stream().sorted().toList();
        System.out.println("Youngest: " + people.get(0));
        System.out.println("Oldest: " + people.get(people.size()-1));
    }
}
