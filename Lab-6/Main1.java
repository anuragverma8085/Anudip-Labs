import java.util.Scanner;

class Animal {
    void makeSound() {
        System.out.println("The animal makes a sound.");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("The dog barks.");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("The cat meows.");
    }
}

public class Main1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose an animal:");
        System.out.println("1. Dog");
        System.out.println("2. Cat");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        Animal a;

        if (choice == 1) {
            a = new Dog();
        } else {
            a = new Cat();
        }

        a.makeSound();

        sc.close();
    }
}
