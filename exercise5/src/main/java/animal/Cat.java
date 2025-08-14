package animal;

import java.util.concurrent.TimeUnit;

//class Cat
public class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public String toString() {
        return "Cat name = " + getName() +
                ", age = " + getAge();
    }

    @Override
    public double goToWalk() {
        double walkingTime = this.getAge() * 0.25;
        try{
            TimeUnit.SECONDS.sleep((long) walkingTime);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return walkingTime;
    }
}
