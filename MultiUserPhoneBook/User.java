
import java.util.ArrayList;

public class User
{

    private String username;
    private String password;

    private ArrayList<Contact> contacts;


    // constructor for creating a user

    public User(String username, String password)
    {
        this.username = username;
        this.password = password;

        contacts = new ArrayList<Contact>();
    }


    // methods for getting user information

    public String getUsername()
    {
        return username;
    }

    public String getPassword()
    {
        return password;
    }

    public ArrayList<Contact> getContacts()
    {
        return contacts;
    }

}

