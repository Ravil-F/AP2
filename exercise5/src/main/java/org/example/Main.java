package org.example;
import util.inputScanner;
import animal.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        start();
    }

    public static void start(){
        inputScanner scanner = new inputScanner();
        int count = scanner.scanNumbers("Enter number array: ", "Could not parse a number. Please, try again. ");

        List<Animal> pets = new ArrayList<>(count);
        String petName;
        int petAge;

        for(int i = 0; i < count; ++i) {
            String tmpStr = scanner.scanPetsType();

            if (tmpStr.equals("dog") || tmpStr.equals("cat")) {
                petName  = scanner.scanLine("Enter pet name: ");
                petAge = (int)scanner.scanMeaning("Enter pet age: ", "Incorrect input. Age <= 0", true);
                if (petAge > 0) {
                    if (tmpStr.equals("dog"))
                        pets.add(new Dog(petName, petAge));
                    else if (tmpStr.equals("cat"))
                        pets.add(new Cat(petName, petAge));
                }
            }
        }


        AnimalIterator iterator = new AnimalIterator(pets);
        while (iterator.hasNext()){
            System.out.printf("%s\n", iterator.next().toString());
        }
    }
}