package org.example;

import animal.Animal;
import animal.Cat;
import animal.Dog;
import util.inputScanner;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        inputScanner scanner = new inputScanner();
        int count = scanner.scanNumbers("Enter number array: ", "Could not parse a number. Please, try again. ");
        List<Animal> pets = new ArrayList<>(count);

        IntStream.range(0, count)
                .forEach(i -> {
                    Animal pet = inputAnimals(scanner);
                    if (pet != null)
                        pets.add(pet);
                });

        finishWalkingTimeAndPrintInfo(pets);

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

    private static void finishWalkingTimeAndPrintInfo(List<Animal> pets) {
        long walkingTime = System.currentTimeMillis();
        ExecutorService executor = Executors.newFixedThreadPool(pets.size());
        List<Future<Void>> futures = new ArrayList<>();

        for (Animal pet : pets) {
                Future<Void> future = executor.submit(() -> {
                long startWalking = System.currentTimeMillis();
                double timeWalk = pet.goToWalk();
                long finishWalking = System.currentTimeMillis();

                double startTime = (startWalking - walkingTime) / 1000.0;
                double endTime = (finishWalking - walkingTime) / 1000.0;

                synchronized (System.out){
                    System.out.printf("%s, start time = %.2f, end time = %.2f\n", pet.toString(), startTime, endTime);
                }
                return null;
            });
            futures.add(future);
        }

        executor.shutdown();

        for (Future<Void> future : futures) {
            try {
                future.get();
            } catch (InterruptedException | ExecutionException e) {
                System.err.println(e.getMessage());
            }
        }

    }
}