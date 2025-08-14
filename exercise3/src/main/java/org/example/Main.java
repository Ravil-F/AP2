package org.example;
import util.inputScanner;
import animal.Animal;
import animal.Cat;
import animal.Dog;
import java.util.List;
import java.util.ArrayList;

import java.util.Scanner;
import java.util.stream.IntStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        inputScanner scanner = new inputScanner();
        int count =  scanner.scanNumbers("Enter number array: ", "Could not parse a number. Please, try again. ");
        List<Animal> pets = new ArrayList<>(count);

        IntStream.range(0, count)
                .forEach (i -> {
                    Animal pet = inputAnimals(scanner);
                    if (pet != null)
                        pets.add(pet);
                });

        List<Animal> resultAnimals = pets.stream().map(animal -> animal.getAge() > 10 ? animal.updateAnimal() : animal).toList();
        resultAnimals.forEach(System.out::println);
      }

    private static Animal inputAnimals(inputScanner scanner) {
        String tmpStr = scanner.scanPetsType();

        if (tmpStr.equals("dog") || tmpStr.equals("cat")) {
            String petName = scanner.scanLine("Enter pet name: ");
            int petAge = (int) scanner.scanMeaning("Enter pet age: ", "Incorrect input. Age <= 0", true);
            if (petAge > 0) {
                switch (tmpStr) {
                    case "dog":
                        return new Dog(petName, petAge);
                    case "cat":
                        return new Cat(petName, petAge);
                }
            }
        }
        return null;
    }
}

