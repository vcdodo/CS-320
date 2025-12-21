package test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import contact.Contact;
import contact.ContactService;

class ContactServiceTest {

    private ContactService service;
    private Contact contact1;
    private Contact contact2;

    @BeforeEach
    void setUp() {
        contact1 = new Contact("1", "John", "Doe", "123 Street", "5551234567");
        contact2 = new Contact("2", "Jane", "Smith", "456 Avenue", "5555678910");
        ArrayList<Contact> contacts = new ArrayList<>();
        contacts.add(contact1);
        contacts.add(contact2);
        service = new ContactService(contacts);
    }

    // ---------------- addContact ----------------
    @Test
    void testAddContactSuccess() {
        Contact newContact = new Contact("3", "Alice", "Brown", "789 Road", "5559999876");
        service.addContact(newContact);
        assertEquals(newContact, service.getContact("3"));
    }

    @Test
    void testAddContactDuplicateIdThrowsException() {
        Contact duplicate = new Contact("1", "Duplicate", "User", "Somewhere", "0123456789");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
    }

    // ---------------- deleteContact ----------------
    @Test
    void testDeleteContactSuccess() {
        service.deleteContact("1");
        assertNull(service.getContact("1"));
    }

    @Test
    void testDeleteContactIdNotFoundThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("99"));
    }

    // ---------------- updateFirstName ----------------
    @Test
    void testUpdateFirstNameSuccess() {
        service.updateFirstName("1", "Michael");
        assertEquals("Michael", service.getContact("1").getFirstName());
    }

    @Test
    void testUpdateFirstNameIdNotFoundThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("99", "NewName"));
    }

    // ---------------- updateLastName ----------------
    @Test
    void testUpdateLastNameSuccess() {
        service.updateLastName("1", "Johnson");
        assertEquals("Johnson", service.getContact("1").getLastName());
    }

    @Test
    void testUpdateLastNameIdNotFoundThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("99", "NewLast"));
    }

    // ---------------- updateAddress ----------------
    @Test
    void testUpdateAddressSuccess() {
        service.updateAddress("1", "999 New Street");
        assertEquals("999 New Street", service.getContact("1").getAddress());
    }

    @Test
    void testUpdateAddressIdNotFoundThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("99", "NoWhere"));
    }

    // ---------------- updateNumber ----------------
    @Test
    void testUpdateNumberSuccess() {
        service.updateNumber("1", "1112223334");
        assertEquals("1112223334", service.getContact("1").getNumber());
    }

    @Test
    void testUpdateNumberIdNotFoundThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.updateNumber("99", "5555433210"));
    }

    // ---------------- getContact ----------------
    @Test
    void testGetContactSuccess() {
        Contact found = service.getContact("1");
        assertNotNull(found);
        assertEquals("John", found.getFirstName());
    }

    @Test
    void testGetContactNotFoundReturnsNull() {
        assertNull(service.getContact("99"));
    }
}
