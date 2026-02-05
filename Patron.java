public class Patron extends Person
{
    // instance variables - replace the example below with your own
    private int memberSince;
    private boolean goodStanding;

    /**
     * Constructor for objects of class Patron
     */
    public Patron(  String n, long p, String e, int m )
    {
        super( n, p, e );
        memberSince = m;
        goodStanding = true;
    }

    public int getMemberSince() { return memberSince; }
    public boolean getStanding() { return goodStanding; }
    public void setStanding( boolean b ) { goodStanding = b; }
    public String toString() { return "Patron " + getName() + ", a member since " + getMemberSince(); }
}