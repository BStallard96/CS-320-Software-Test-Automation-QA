package contact;

import java.util.ArrayList;

public class ContactService {

    private ArrayList<Contact> contacts = new ArrayList<Contact>();

    public void addContact(Contact contact) {

        for (Contact existingContact : contacts) {
            if (existingContact.getContactId().equals(contact.getContactId())) {
                throw new IllegalArgumentException("Contact ID already exists");
            }
        }

        contacts.add(contact);
    }

    public void deleteContact(String contactId) {

        Contact contactToDelete = findContact(contactId);

        if (contactToDelete == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        contacts.remove(contactToDelete);
    }

    public void updateContact(String contactId, String firstName,
            String lastName, String phone, String address) {

        Contact contactToUpdate = findContact(contactId);

        if (contactToUpdate == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        contactToUpdate.setFirstName(firstName);
        contactToUpdate.setLastName(lastName);
        contactToUpdate.setPhone(phone);
        contactToUpdate.setAddress(address);
    }

    public Contact findContact(String contactId) {

        for (Contact contact : contacts) {
            if (contact.getContactId().equals(contactId)) {
                return contact;
            }
        }

        return null;
    }
}