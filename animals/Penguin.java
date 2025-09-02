package zoo.animals;

public class Penguin extends Animal implements Swimmable, Flyable {

    public Penguin(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Honk!");
    }

    @Override
    public void move() {
        System.out.println(name + " is waddling");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming");
    }

    @Override
    public void fly() {
        System.out.println("Penguins can't fly!");
    }
}
