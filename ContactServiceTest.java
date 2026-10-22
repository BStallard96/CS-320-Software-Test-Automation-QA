package contact;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();

        contact = new Contact(
                "123",
                "John",
                "Smith",
                "1234567890",
                "123 Main St");
    }

    @Test
    void testAddContact() {
        service.addContact(contact);

        assertEquals(contact, service.findContact("123"));
    }

    @Test
    void testDuplicateContactId() {
        service.addContact(contact);

        Contact secondContact = new Contact(
                "123",
                "Jane",
                "Jones",
                "0987654321",
                "456 Main St");

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(secondContact);
        });
    }

    @Test
    void testDeleteContact() {
        service.addContact(contact);

        service.deleteContact("123");

        assertNull(service.findContact("123"));
    }

    @Test
    void testDeleteContactNotFound() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("999");
        });
    }

    @Test
    void testUpdateContact() {
        service.addContact(contact);

        service.updateContact(
                "123",
                "Jane",
                "Jones",
                "0987654321",
                "456 Oak St");

        Contact updatedContact = service.findContact("123");

        assertEquals("Jane", updatedContact.getFirstName());
        assertEquals("Jones", updatedContact.getLastName());
        assertEquals("0987654321", updatedContact.getPhone());
        assertEquals("456 Oak St", updatedContact.getAddress());

        // The ID should remain unchanged.
        assertEquals("123", updatedContact.getContactId());
    }

    @Test
    void testUpdateContactNotFound() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateContact(
                    "999",
                    "Jane",
                    "Jones",
                    "0987654321",
                    "456 Oak St");
        });
    }
}