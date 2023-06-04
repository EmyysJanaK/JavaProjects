package OopConcepts.packageName;

// AnimalGuessingGame.java
import java.util.Scanner;

public class AnimalGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Animal[] animals = { new Dog("Dog"), new Cat("Cat"), new Bird("Bird") };

        System.out.println("Welcome to the Animal Guessing Game!");
        System.out.println("Think of an animal, and I will try to guess it!");

        boolean correctGuess = false;
        while (!correctGuess) {
            System.out.println("Does the animal you're thinking of make a sound? (yes/no)");
            String answer = scanner.nextLine();

            if (answer.equalsIgnoreCase("yes")) {
                System.out.println("Which animal makes this sound: Woof! Meow! Chirp! ?");
                String guessedAnimal = scanner.nextLine();

                for (Animal animal : animals) {
                    if (animal.getName().equalsIgnoreCase(guessedAnimal)) {
                        correctGuess = true;
                        System.out.println("You were thinking of a " + animal.getName() + "! I guessed it!");
                        animal.makeSound();
                        break;
                    }
                }

                if (!correctGuess) {
                    System.out.println("Sorry, I couldn't guess the animal. Let me try again.");
                }
            } else if (answer.equalsIgnoreCase("no")) {
                System.out.println("Sorry, I cannot guess the animal if it doesn't make a sound. Let me try again.");
            } else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
            }
        }

        System.out.println("Thanks for playing the Animal Guessing Game!");
        scanner.close();
    }
}