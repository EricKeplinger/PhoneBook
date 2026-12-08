package at.fhooe.sail.oos.ex05.phonebook;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * A sample program demonstrating the usage of the {@link PhoneBook} class.
 * <p>
 * The program reads entries from the file {@code phonebook.txt}, where each
 * line contains a name and a phone number separated by whitespace. It then
 * prints the phone book sorted by name and lets the user look up phone
 * numbers interactively until {@code X} is entered.
 */
class PhoneBookSample {

    /**
     * Entry point of the program. Reads the phone book from
     * {@code phonebook.txt}, prints it sorted by name and answers
     * lookup requests from the console.
     * <p>
     * Errors are reported on the console: duplicate names, a full phone book,
     * a missing input file and names that cannot be found.
     */
    static void main() {
        PhoneBook book = new PhoneBook(1000);
        String name;
        int phone;
        try (Scanner in = new Scanner(new File("phonebook.txt"))){
            while (in.hasNext()) {
                name = in.next();
                phone = in.nextInt();
                if(!book.enter(name, phone)){
                  IO.println(name + "´s name is already inside the phonebook!");
                };
            }
        } catch (OverflowException e){
            IO.println(e.getMessage());
        } catch (FileNotFoundException e) {
            IO.println("phonebook.txt can´t be found!");
        }

        book.sortEntries();
        IO.println(book.toString());

        name = IO.readln("Name (or 'X' to quit): ");
        while (!name.equals("X")) {
            try {
                phone = book.lookup(name);
                if (phone >= 0)
                    IO.println("Phone number = " + phone);
            } catch (NameNotFoundException e){
                IO.println(e.getMessage());
            }
            name = IO.readln("Name (or 'X' to quit): ");
        }
    }
}