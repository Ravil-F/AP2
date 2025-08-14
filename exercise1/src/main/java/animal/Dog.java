package animal;

//class Dog
public class Dog extends Animal {
    public Dog(String name, int age, double weight) {
        super(name, age, weight);
    }

//    «Dog name = [имя_питомца], age = [возраст_питомца], mass = [масса_питомца], feed = [порция_питомца]»
    @Override
    public String toString() {
        return String.format("Dog name = %s, age = %d, mass = %.2f, feed = %.2f", getName(), getAge(), getWeight(), getFeedInfoKg());
    }

//     `количество корма = масса питомца * 0.3`.
    @Override
    public double getFeedInfoKg() {
        return getWeight() * 0.3;
    }
}
