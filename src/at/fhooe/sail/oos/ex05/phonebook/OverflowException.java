package at.fhooe.sail.oos.ex05.phonebook;

/**
 * Thrown to indicate that an entry cannot be added to a {@link PhoneBook}
 * because it has reached its maximum capacity.
 */
class OverflowException extends Exception { // all exceptions inherit from class Exception
    private final int stackSize;

    /**
     * Constructs an OverflowException with a message containing the
     * capacity of the full phone book.
     *
     * @param stackSize the capacity of the phone book
     */
    OverflowException(int stackSize) {
        super("Phone book is already full! Maximum capacity is " + stackSize); // add stack size to error message
        this.stackSize = stackSize;
    }

    /**
     * Returns the capacity of the phone book that overflowed.
     *
     * @return the capacity of the phone book
     */
    public int getStackSize() {
        return stackSize;
    }
}
