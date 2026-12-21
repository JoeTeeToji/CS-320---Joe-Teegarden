/*
 * ContactServiceTest.java
 * Author: Joe Teegarden
 * CS 320 Module Three Milestone
 *
 * Unit tests for the ContactService class. Covers adding with a unique ID,
 * deleting by ID, and updating each field that's allowed to change.
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;

    // start every test with a fresh service that has one contact in it
    @BeforeEach
    public void setUp() {
        service = new ContactService();
        service.addContact(new Contact("1", "Joe", "Teegarden", "8045551234", "123 Main St"));
    }

    // add tests
    @Test
    public void testAddContact() {
        service.addContact(new Contact("2", "Sam", "Smith", "8045559876", "456 Oak Ave"));
        assertEquals("Sam", service.getContact("2").getFirstName());
    }

    @Test
    public void testAddDuplicateIdFails() {
        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(new Contact("1", "Sam", "Smith", "8045559876", "456 Oak Ave")));
    }

    @Test
    public void testAddNullContactFails() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    // delete tests
    @Test
    public void testDeleteContact() {
        service.deleteContact("1");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("1"));
    }

    @Test
    public void testDeleteMissingContactFails() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("99"));
    }

    // update tests
    @Test
    public void testUpdateFirstName() {
        service.updateFirstName("1", "Joseph");
        assertEquals("Joseph", service.getContact("1").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        service.updateLastName("1", "Smith");
        assertEquals("Smith", service.getContact("1").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        service.updatePhone("1", "8045550000");
        assertEquals("8045550000", service.getContact("1").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        service.updateAddress("1", "789 Pine Rd");
        assertEquals("789 Pine Rd", service.getContact("1").getAddress());
    }

    // updates should still follow the Contact rules
    @Test
    public void testUpdateWithInvalidValueFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("1", "Christopher"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("1", null));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1", "12345"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("1", "1234 Long Street Name Richmond VA"));
    }

    @Test
    public void testUpdateMissingContactFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("99", "Joseph"));
    }
}
