package zoo;

import zoo.animals.*;

public class Main {
    public static void main(String[] args) {

        Dog dog = new Dog("Rex", 5);
        dog.makeSound();
        dog.move();
        dog.sleep();
        dog.swim();
        dog.bark();
        dog.bark(10);

        System.out.println("------------");

        Eagle eagle = new Eagle("EagleEye", 3);
        eagle.makeSound();
        eagle.move();
        eagle.sleep();
        eagle.fly();

        System.out.println("------------");

        Penguin penguin = new Penguin("Pingu", 2);
        penguin.makeSound();
        penguin.move();
        penguin.sleep();
        penguin.swim();
        penguin.fly();
    }
}
