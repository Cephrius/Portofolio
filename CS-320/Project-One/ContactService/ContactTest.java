package contact;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContactTest {
    private Contact validContact() { return new Contact("C001", "Jordan", "Smith", "5551234567", "42 Sample Street"); }
    @Test void acceptsValidContactAndExposesFields() {
        Contact c = validContact();
        assertEquals("C001", c.getContactId()); assertEquals("Jordan", c.getContactFirstName());
        assertEquals("Smith", c.getContactLastName()); assertEquals("5551234567", c.getContactPhoneNumber());
        assertEquals("42 Sample Street", c.getContactAddress());
    }
    @Test void rejectsNullAndOversizedIds() {
        assertThrows(IllegalArgumentException.class, () -> new Contact(null, "A", "B", "5551234567", "Address"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("12345678901", "A", "B", "5551234567", "Address"));
    }
    @Test void rejectsNullAndOversizedNames() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("C1", null, "B", "5551234567", "Address"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C1", "12345678901", "B", "5551234567", "Address"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C1", "A", null, "5551234567", "Address"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C1", "A", "12345678901", "5551234567", "Address"));
    }
    @Test void rejectsInvalidPhoneNumber() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("C1", "A", "B", null, "Address"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C1", "A", "B", "123456789", "Address"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C1", "A", "B", "12345678901", "Address"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C1", "A", "B", "12345abcde", "Address"));
    }
    @Test void rejectsNullAndOversizedAddress() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("C1", "A", "B", "5551234567", null));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C1", "A", "B", "5551234567", "1234567890123456789012345678901"));
    }
    @Test void contactIdHasNoMutator() { assertEquals("C001", validContact().getContactId()); }
}
