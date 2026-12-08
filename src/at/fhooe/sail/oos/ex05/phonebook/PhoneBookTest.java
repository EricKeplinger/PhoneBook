package at.fhooe.sail.oos.ex05.phonebook;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class PhoneBookTest {
    private PhoneBook book;

    @BeforeEach
    void setUp() {
        book = new PhoneBook(3);
    }

    @Test
    void enterAndLookup() throws Exception {
        assertTrue(book.enter("Maier", 8768878));
        assertEquals(8768878, book.lookup("Maier"));
    }

    @Test
    void enterDuplicateReturnsFalse() throws Exception {
        book.enter("Maier", 8768878);
        assertFalse(book.enter("Maier", 1111111));
        assertEquals(8768878, book.lookup("Maier"));
    }

    @Test
    void enterIntoFullBookThrowsOverflowException() throws Exception {
        book.enter("Maier", 1);
        book.enter("Mayr", 2);
        book.enter("Meier", 3);
        assertThrows(OverflowException.class, () -> book.enter("Weber", 4));
    }

    @Test
    void lookupMissingNameThrowsNameNotFoundException() throws Exception {
        book.enter("Maier", 1);
        assertThrows(NameNotFoundException.class, () -> book.lookup("Weber"));
    }

    @Test
    void sortEntriesSortsByName() throws Exception {
        book.enter("Weber", 2);
        book.enter("Fischer", 1);
        book.sortEntries();
        String ls = System.lineSeparator();
        assertEquals("Fischer 1" + ls + "Weber 2" + ls, book.toString());
    }
}
