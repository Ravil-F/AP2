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
        int petAge;
        List<Animal> pets = new ArrayList<>();
        String petName;

        for(int i = 0; i < n; ++i) {
            String tmpStr = line.scanPetsType();

            if (tmpStr.equals("dog") || tmpStr.equals("cat")) {
                petName  = line.scanLine("Enter pet name: ");
                petAge = (int)line.scanMeaning("Enter pet age: ", "Incorrect input. Age <= 0", true);
                if (petAge > 0) {
                    if (tmpStr.equals("dog"))
                        pets.add(new Dog(petName, petAge));
                    else if (tmpStr.equals("cat"))
                        pets.add(new Cat(petName, petAge));
                }
            }
        }

        for(Animal pet : pets){
            System.out.println(pet.toString());
        }

    }
}

