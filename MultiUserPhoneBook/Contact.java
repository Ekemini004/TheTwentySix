
public class Contact
{

    private String name;
    private String phoneNumber;
    private String emailAddress;


    // constructor for creating a contact

    public Contact(String name, String phoneNumber, String emailAddress)
    {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }


    // methods for getting contact information

    public String getName()
    {
        return name;
    }

    public String getPhoneNumber()
    {
        return phoneNumber;
    }

    public String getEmailAddress()
    {
        return emailAddress;
    }

}

