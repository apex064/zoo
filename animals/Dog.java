package zoo.animals;

public class Dog extends Animal implements Swimmable {

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof Woof!");
    }

    @Override
    public void move() {
        System.out.println(name + " is running");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming");
    }

    // Method overloading
    public void bark() {
        System.out.println(name + " barks normally");
    }

    public void bark(int volume) {
        System.out.println(name + " barks at volume: " + volume);
    }
}
