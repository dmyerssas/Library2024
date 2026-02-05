
/**
 * Write a description of class Librarian here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Librarian extends Person
{
    // instance variables - replace the example below with your own
    private String jobTitle;

    /**
     * Constructor for objects of class Librarian
     */
    public Librarian(  String n, long p, String e, String j )
    {
        super( n, p, e );
        jobTitle = j;
    }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String j) { jobTitle = j; }
    public String toString() { return "Librarian " + getName() + ",  " + getJobTitle(); }
}
