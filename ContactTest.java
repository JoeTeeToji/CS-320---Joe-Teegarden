/*
 * ContactTest.java
 * Author: Joe Teegarden
 * CS 320 Module Three Milestone
 *
 * Unit tests for the Contact class. Each requirement has a test for valid
 * input and tests for the values that should be rejected.
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class ContactTest {

    // valid contact gets created with all the right values
    @Test
    public void testContactCreatedCorrectly() {
        Contact contact = new Contact("1234567890", "Joe", "Teegarden", "8045551234", "123 Main St Richmond VA");
        assertEquals("1234567890", contact.getContactId());
        assertEquals("Joe", contact.getFirstName());
        assertEquals("Teegarden", contact.getLastName());
        assertEquals("8045551234", contact.getPhone());
        assertEquals("123 Main St Richmond VA", contact.getAddress());
    }

    // contact ID tests
    @Test
    public void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "Joe", "Teegarden", "8045551234", "123 Main St"));
    }

    @Test
    public void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "Joe", "Teegarden", "8045551234", "123 Main St"));
    }

    // first name tests
    @Test
    public void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Christopher", "Teegarden", "8045551234", "123 Main St"));
    }

    @Test
    public void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", null, "Teegarden", "8045551234", "123 Main St"));
    }

    // last name tests
    @Test
    public void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Joe", "Teegardenss", "8045551234", "123 Main St"));
    }

    @Test
    public void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Joe", null, "8045551234", "123 Main St"));
    }

    // phone tests
    @Test
    public void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Joe", "Teegarden", "804555123", "123 Main St"));
    }

    @Test
    public void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Joe", "Teegarden", "80455512345", "123 Main St"));
    }

    @Test
    public void testPhoneNotDigits() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Joe", "Teegarden", "804555abcd", "123 Main St"));
    }

    @Test
    public void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Joe", "Teegarden", null, "123 Main St"));
    }

    // address tests
    @Test
    public void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Joe", "Teegarden", "8045551234", "1234 Long Street Name Richmond VA"));
    }

    @Test
    public void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Joe", "Teegarden", "8045551234", null));
    }

    // values right at the max length should still be allowed
    @Test
    public void testMaxLengthValuesAllowed() {
        Contact contact = new Contact("1234567890", "Abcdefghij", "Abcdefghij", "8045551234", "123456789012345678901234567890");
        assertEquals("Abcdefghij", contact.getFirstName());
        assertEquals("123456789012345678901234567890", contact.getAddress());
    }

    // setters should also reject bad values after the contact is created
    @Test
    public void testSettersRejectBadValues() {
        Contact contact = new Contact("1", "Joe", "Teegarden", "8045551234", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("Teegardenss"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123"));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
    }
}
