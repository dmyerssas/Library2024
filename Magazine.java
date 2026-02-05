public class Magazine extends Book
{

    // Fields
    private int frequency;
    
    // Constructors
    Magazine( String t, String a, int y, long i, int p, int f ) {
        super( t, a, y, i, p, false );
        frequency = f;
        setCheckoutable(false);
    }
    
    // Methods
    public int getFrequency() { return frequency; }
    public String toString() { return "The magazine " + getTitle() + " by " + getCreator() + " published " + getFrequency() + " times per year starting in " + getYear() + "."; }


}