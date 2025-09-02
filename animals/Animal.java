package zoo.animals;

public abstract class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Abstract methods
    public abstract void makeSound();
    public abstract void move();

    // Concrete method
    public void sleep() {
        System.out.println(name + " is sleeping");
    }
}
