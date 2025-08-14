package animal;

public abstract class Animal {
    private final String name;
    private final int age;

    public Animal(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName(){ return this.name; }
    public int getAge(){ return this.age; }
    public abstract double goToWalk();
}