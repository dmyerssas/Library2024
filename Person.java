public class Person
{

    // Fields
    private String name, email;
    private long phone;
    
    // Constructors
    Person( String n, long p, String e ) {
        name = n;
        phone = p;
        email = e;
    }
    
    // Methods
    public String getName() { return name; }
    public long getPhone() {return phone; }
    public String getEmail() { return email; }
    public void setName( String n ) { name = n; }
    public void setPhone( long p ) { phone = p; }
    public void setEmail( String e ) { email = e; }
    public String toString() { return getName() + ", " + getPhone() + ", " + getEmail(); }


}