package animal;

import java.util.concurrent.TimeUnit;

//class Dog
public class Dog extends Animal {
    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public String toString() {
        return "Dog name = " + getName() +
                ", age = " + getAge();
    }

    @Override
    public double goToWalk() {
        double walkingTime = this.getAge() * 0.5;
        try {
            TimeUnit.SECONDS.sleep((long)walkingTime);
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
        return walkingTime;
    }
}
