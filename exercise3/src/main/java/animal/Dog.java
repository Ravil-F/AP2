package animal;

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
    public Animal updateAnimal() {
        return new Dog(this.getName(), this.getAge() + 1);
    }
}
