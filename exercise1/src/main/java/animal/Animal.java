package animal;

public abstract class Animal {
    private final String name;
    private final int age;
    private final double weight;

    public Animal(String name, int age, double weight){
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    public String getName(){ return this.name; }
    public int getAge(){ return this.age; }
    public  double getWeight() { return this.weight; }

    public abstract double getFeedInfoKg();
}

