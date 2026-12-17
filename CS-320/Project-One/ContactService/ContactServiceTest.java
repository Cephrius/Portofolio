package contact;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContactServiceTest {
    private Contact contact(String id, String first, String last, String phone, String address) { return new Contact(id, first, last, phone, address); }
    @Test void addsContactsWithUniqueIds() {
        ContactService service = new ContactService();
        assertDoesNotThrow(() -> service.addContact(contact("C001", "Jordan", "Smith", "5551234567", "42 Sample Street")));
        assertDoesNotThrow(() -> service.addContact(contact("C002", "Taylor", "Jones", "5559876543", "10 Test Avenue")));
    }
    @Test void rejectsDuplicateId() {
        ContactService service = new ContactService();
        service.addContact(contact("C001", "Jordan", "Smith", "5551234567", "42 Sample Street"));
        assertThrows(IllegalArgumentException.class, () -> service.addContact(contact("C001", "Taylor", "Jones", "5559876543", "10 Test Avenue")));
    }
    @Test void deletesContactAndAllowsIdReuse() {
        ContactService service = new ContactService();
        service.addContact(contact("C001", "Jordan", "Smith", "5551234567", "42 Sample Street"));
        service.deleteContact("C001");
        assertDoesNotThrow(() -> service.addContact(contact("C001", "Taylor", "Jones", "5559876543", "10 Test Avenue")));
    }
    @Test void updatesEachMutableFieldOnRequestedContact() {
        ContactService service = new ContactService();
        Contact target = contact("C001", "Jordan", "Smith", "5551234567", "42 Sample Street");
        Contact other = contact("C002", "Taylor", "Jones", "5559876543", "10 Test Avenue");
        service.addContact(target); service.addContact(other);
        service.UpdateFirstName("C001", "Morgan"); service.UpdateLastName("C001", "Reed");
        service.updateContactPhoneNumber("C001", "5550001111"); service.updateContactAddress("C001", "99 New Sample Road");
        assertEquals("Morgan", target.getContactFirstName()); assertEquals("Reed", target.getContactLastName());
        assertEquals("5550001111", target.getContactPhoneNumber()); assertEquals("99 New Sample Road", target.getContactAddress());
        assertEquals("C001", target.getContactId()); assertEquals("Taylor", other.getContactFirstName());
    }
    @Test void throwsForUnknownContact() {
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("missing"));
        assertThrows(IllegalArgumentException.class, () -> service.UpdateFirstName("missing", "Morgan"));
    }
}
