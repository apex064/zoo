package zoo.animals;

public class Eagle extends Animal implements Flyable {

    public Eagle(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Screech!");
    }

    @Override
    public void move() {
        System.out.println(name + " is walking");
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying high");
    }
}
