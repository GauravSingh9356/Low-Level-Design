package OOPS;

import java.util.Scanner;

public class AbstractDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Input names for dog and cat
        String dName = scanner.nextLine();
        String cName = scanner.nextLine();
        // Create Dog objects
        Animal dog = new Dog(dName);
        dog.makeSound();
        // Create Cat objects
        Animal cat = new Cat(cName);
        cat.makeSound();
        scanner.close();
    }
}

abstract class Animal {
    String name;
    abstract void makeSound();
}

class Dog extends Animal {
    public Dog(String name) {
        this.name = name;
    }

    @Override
    void makeSound() {
        System.out.println("The dog " + name + " says : Woof!");
    }
}

class Cat extends Animal {
    Cat(String name) {
        this.name = name;
    }

    @Override
    void makeSound() {
        System.out.println("The cat " + name + " says : Meow!");
    }
}
