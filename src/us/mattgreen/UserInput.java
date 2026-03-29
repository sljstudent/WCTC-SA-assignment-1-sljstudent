package us.mattgreen;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInput {

    private Scanner keyboard = new Scanner(System.in);
    private ArrayList<Talkable> zoo;

    public UserInput(ArrayList<Talkable> zoo) {
        this.zoo = zoo;
    }

    public void addAnimal() {

        System.out.println("What type would you like to create?");
        System.out.println("1 - Dog");
        System.out.println("2 - Cat");
        System.out.println("3 - Teacher");
        System.out.println("Enter your choice! -> ");

        try {

            int choice = Integer.parseInt(keyboard.nextLine());
//switch case to handle user input options.
            switch (choice) {

                case 1:
                    createDog();
                    break;

                case 2:
                    createCat();
                    break;

                case 3:
                    createTeacher();
                    break;

                default:
                    System.out.println("invalid choice");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
//lets make a dog!
    private void createDog() {
        try {
            System.out.println("Please enter the dogs name:");
            String name = keyboard.nextLine();

            System.out.println("Is the dog friendly? (true/false)");
            boolean friendly = Boolean.parseBoolean(keyboard.nextLine());

            zoo.add(new Dog(friendly, name));

        } catch (Exception e) {
            System.out.println("Error creating dog.");
        }
    }


    //lets do a cat!
    private void createCat() {
        try {
            System.out.println("Enter cat name:");
            String name = keyboard.nextLine();

            System.out.println("How many mice has it killed?");
            int mice = Integer.parseInt(keyboard.nextLine());

            zoo.add(new Cat(mice, name));

        } catch (NumberFormatException e) {
            System.out.println("invalid input");
        }
    }

    //why is a teacher being added to the zoo! lol.
    private void createTeacher() {
        try {
            System.out.println("Please enter teacher name:");
            String name = keyboard.nextLine();

            System.out.println("Please enter age:");
            int age = Integer.parseInt(keyboard.nextLine());

            zoo.add(new Teacher(age, name));

        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }
}