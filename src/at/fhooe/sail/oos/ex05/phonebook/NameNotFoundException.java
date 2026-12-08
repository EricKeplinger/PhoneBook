package at.fhooe.sail.oos.ex05.phonebook;

/**
 * Thrown to indicate that a name could not be found in a {@link PhoneBook}.
 */
class NameNotFoundException extends Exception {

    /**
     * Constructs a NameNotFoundException with a message containing
     * the name that was not found.
     *
     * @param name the name that could not be found
     */
    NameNotFoundException(String name) {
        super(name + " can´t be found!");
    }
}
