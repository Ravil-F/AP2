package animal;

public abstract class Animal {
    private final String name;
    private final int age;

    public Animal(String name, int age){
        this.name = name;
        this.age = age;
    }

    public abstract Animal updateAnimal();
    public String getName(){ return this.name; }
    public int getAge(){ return this.age; }
}