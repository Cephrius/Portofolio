package contact;

import java.util.ArrayList;
import java.util.List;

public class ContactService {
    private final List<Contact> contactList = new ArrayList<>();
    public void addContact(Contact newContact) {
        for (Contact existingContact : contactList) {
            if (existingContact.getContactId().equals(newContact.getContactId())) throw new IllegalArgumentException("This Contact Already exists.");
        }
        contactList.add(newContact);
    }
    public void deleteContact(String contactId) { contactList.remove(findContact(contactId)); }
    public void UpdateFirstName(String contactId, String value) { findContact(contactId).setContactFirstName(value); }
    public void UpdateLastName(String contactId, String value) { findContact(contactId).setContactLastName(value); }
    public void updateContactPhoneNumber(String contactId, String value) { findContact(contactId).setContactPhoneNumber(value); }
    public void updateContactAddress(String contactId, String value) { findContact(contactId).setContactAddress(value); }
    private Contact findContact(String contactId) {
        for (Contact contact : contactList) if (contact.getContactId().equals(contactId)) return contact;
        throw new IllegalArgumentException("Contact not found.");
    }
}
