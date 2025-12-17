import java.util.Scanner;

public class Madlibs{

    public static void main(String[]args){

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a noun: ");
        String noun1 = input.nextLine();
        System.out.print("Enter a adjective: ");
        String adj1 = input.nextLine();
        System.out.print("Enter an noun: ");
        String noun2 = input.nextLine();
        System.out.print("Enter an verb: ");
        String verb1 = input.nextLine();
        System.out.print("Enter a name: ");
        String name1 = input.nextLine();
        System.out.print("Enter a name: ");
        String name2 = input.nextLine();
        System.out.print("Enter a noun: ");
        String noun3 = input.nextLine();
        System.out.print("Enter a verb(ending in ing): ");
        String verb2 = input.nextLine();
        System.out.print("Enter a noun: ");
        String specNoun = input.nextLine();
        System.out.print("Enter a noun: ");
        String noun4 = input.nextLine();



        System.out.println("Here is your story:");
        System.out.println("Once upon a " + noun1 + " , the " + adj1 + " " + noun2 + " squealed while attempting to " + verb1 + ". After, " + name1 + " and " + name2 + " went to the market to buy some " + noun3 + " then " + name1 + " and " + name2 + " went to " + verb2 + ". During this, a " + specNoun + " fell through the ceiling and landed beside the " + noun4 + ". Ever since, " + name1 + " and " + name2 + "haven't been able to look at " + specNoun + " the same."); 
    }

}