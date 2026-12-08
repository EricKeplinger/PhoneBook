package at.fhooe.sail.oos.ex05.phonebook;

/**
 * Represents an entry in the phone book with a name and phone number.
 *
 * Entries are immutable and can be compared by name, which allows a
 * phone book to sort its entries alphabetically.
 */
class Entry implements Comparable{
	private final String name;
	private final int phone;

	/**
	 * Constructs an Entry with the specified name and phone number.
	 *
	 * @param name  the name of the person
	 * @param phone the phone number of the person
	 */
	Entry(String name, int phone) {
		this.name = name;
		this.phone = phone;
	}

	/**
	 * Returns the phone number of this entry.
	 *
	 * @return the phone number
	 */
	public int getPhone() {
		return phone;
	}

	/**
	 * Returns the name of this entry.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Compares this entry with another entry by name in lexicographic order
	 * (as defined by {@link String#compareTo(String)}).
	 *
	 * @param obj the entry to compare with
	 * @return a negative value if this entry's name comes before the other name,
	 *         zero if both names are equal, a positive value otherwise
	 * @throws ClassCastException   if {@code obj} is not an {@code Entry}
	 * @throws NullPointerException if {@code obj} is {@code null}
	 */
	@Override
	public int compareTo(Object obj){
		Entry e = (Entry)obj;
		return name.compareTo(e.name);
	}

	/**
	 * Returns a string representation of this entry in the form
	 * {@code "name phone"}, e.g. {@code "Maier 8768878"}.
	 *
	 * @return the name and phone number separated by a space
	 */
	@Override
	public String toString(){
		return name + " " + phone;
	}
}