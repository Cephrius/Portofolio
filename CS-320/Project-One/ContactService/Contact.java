package contact;

public class Contact {
    private final String contactId;
    private String contactFirstName;
    private String contactLastName;
    private String contactPhoneNumber;
    private String contactAddress;

    public Contact(String contactId, String contactFirstName, String contactLastName,
                   String contactPhoneNumber, String contactAddress) {
        if (contactId == null || contactId.length() > 10) throw new IllegalArgumentException("Invalid Contact Id.");
        if (contactFirstName == null || contactFirstName.length() > 10) throw new IllegalArgumentException("Invalid First Name.");
        if (contactLastName == null || contactLastName.length() > 10) throw new IllegalArgumentException("Invalid Last Name.");
        if (contactPhoneNumber == null || !contactPhoneNumber.matches("[0-9]{10}")) throw new IllegalArgumentException("Invalid Phone Number.");
        if (contactAddress == null || contactAddress.length() > 30) throw new IllegalArgumentException("Invalid Address.");
        this.contactId = contactId;
        this.contactFirstName = contactFirstName;
        this.contactLastName = contactLastName;
        this.contactPhoneNumber = contactPhoneNumber;
        this.contactAddress = contactAddress;
    }

    public String getContactId() { return contactId; }
    public String getContactFirstName() { return contactFirstName; }
    public void setContactFirstName(String value) { this.contactFirstName = value; }
    public String getContactLastName() { return contactLastName; }
    public void setContactLastName(String value) { this.contactLastName = value; }
    public String getContactPhoneNumber() { return contactPhoneNumber; }
    public void setContactPhoneNumber(String value) { this.contactPhoneNumber = value; }
    public String getContactAddress() { return contactAddress; }
    public void setContactAddress(String value) { this.contactAddress = value; }
}
