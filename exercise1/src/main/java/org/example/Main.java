package org.example;
import animal.Animal;
import animal.Dog;
import animal.Cat;
import util.inputScanner;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        start();
    }

    static void start(){
        inputScanner line = new inputScanner();
        int n = line.scanNumbers("Enter number array: ", "Could not parse a number. Please, try again. ");
        List<Animal> pets = new ArrayList<>();

        for(int i = 0; i < n; ++i) {
            String tmpStr = line.scanPetsType();
            if (tmpStr.equals("dog") || tmpStr.equals("cat")) {
                subStart(pets, tmpStr);
            }
        }

        for(Animal pet : pets){
            System.out.println(pet.toString());
        }

    }

    static void subStart(List<Animal> pets, String tmpStr){
        inputScanner line = new inputScanner();
        String petName;
        double petWeight;
        int petAge;

        petName = line.scanLine("Enter pet name: ");
        petAge = (int) line.scanMeaning("Enter pet age: ", "Incorrect input. Age <= 0. ", true);
        if (petAge > 0) {
            petWeight = line.scanMeaning("Enter pet weight: ", "Incorrect input. Mass <= 0", false).doubleValue();
            if (petWeight > 0) {
                if (tmpStr.equals("dog"))
                    pets.add(new Dog(petName, petAge, petWeight));
                else if (tmpStr.equals("cat"))
                    pets.add(new Cat(petName, petAge, petWeight));
            }
        }
    }
}