package animal;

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
    public Animal updateAnimal() {
        return new Cat(this.getName(), this.getAge() + 1);
    }
}
