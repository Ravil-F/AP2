package org.example;
import animal.*;
import util.inputScanner;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        start();
    }

    static void start(){
        inputScanner line = new inputScanner();
        int n = line.scanNumbers("Enter number array: ", "Could not parse a number. Please, try again. ");
        int petAge;
        List<Animal> pets = new ArrayList<>();
        String petName;

        for(int i = 0; i < n; ++i) {
            String tmpStr = line.scanPetsType();

            if (tmpStr.equals("dog") || tmpStr.equals("cat")
                || tmpStr.equals("guinea") || tmpStr.equals("hamster")) {
                petName  = line.scanLine("Enter pet name: ");
                petAge = (int)line.scanMeaning("Enter pet age: ", "Incorrect input. Age <= 0", true);
                if (petAge > 0) {
                    switch (tmpStr) {
                        case "dog":
                            pets.add(new Dog(petName, petAge));
                            break;
                        case "cat":
                            pets.add(new Cat(petName, petAge));
                            break;
                        case "guinea":
                            pets.add(new GuineaPig(petName, petAge));
                            break;
                        case "hamster":
                            pets.add(new Hamster(petName, petAge));
                            break;
                    }
                }
            }
        }

        pets.sort(Comparator.comparing(animal -> animal instanceof Omnivore));        pets.sort(Comparator.comparing(animal -> animal instanceof Omnivore));
        for(Animal pet : pets){
            System.out.println(pet.toString());
        }

    }
}

