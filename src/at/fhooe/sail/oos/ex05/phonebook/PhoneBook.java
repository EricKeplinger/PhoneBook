package at.fhooe.sail.oos.ex05.phonebook;

import java.util.Arrays;

/**
 * Represents a phone book that can store multiple entries.
 *
 * Names are unique within a phone book. Errors are reported by exceptions:
 * an {@link OverflowException} if the phone book is full, and a
 * {@link NameNotFoundException} if a name cannot be found.
 */
class PhoneBook {
	private final Entry[] entries;
	private int nEntries;

	/**
	 * Constructs a PhoneBook with the specified size.
	 *
	 * @param size the maximum number of entries the phone book can hold
	 */
	PhoneBook(int size) {
		entries = new Entry[size];
		nEntries = 0;
	}

	/**
	 * Adds a new entry to the phone book.
	 *
	 * @param name  the name of the person
	 * @param phone the phone number of the person
	 * @return true if the entry was added successfully, false if the name already exists
	 * @throws OverflowException if the phone book is full
	 */
	boolean enter(String name, int phone) throws OverflowException{
		if (nEntries < entries.length) {
			try {
				lookup(name);
				return false;
			} catch (NameNotFoundException e) {
				entries[nEntries++] = new Entry(name, phone);
				return true;
			}

		}
		throw new OverflowException(entries.length);
	}

	/**
	 * Looks up the phone number of a person by their name.
	 *
	 * @param name the name of the person
	 * @return the phone number of the person
	 * @throws NameNotFoundException if the person is not found
	 */
	int lookup(String name) throws NameNotFoundException{
		int i = 0;
		while (i < nEntries && !name.equals(entries[i].getName()))
			i++;
		// i >= nEntries || name.equals(book[i].name)
		if (i < nEntries)
			return entries[i].getPhone();
		throw new NameNotFoundException(name);
	}

	/**
	 * Returns a string representation of the phone book, with one entry
	 * per line in their current order (see {@link Entry#toString()}).
	 *
	 * @return all entries, each followed by a line separator;
	 *         an empty string if the phone book is empty
	 */
	@Override
	public String toString(){
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < nEntries; i++){
			sb.append(entries[i].toString() + System.lineSeparator());
		}
		return sb.toString();
	}

	/**
	 * Sorts the entries alphabetically by name in ascending order
	 * (see {@link Entry#compareTo(Object)}).
	 * Only the occupied part of the array is sorted.
	 */
	void sortEntries(){
		Arrays.sort(entries, 0, nEntries);
	}
}