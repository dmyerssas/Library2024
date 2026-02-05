public class DVD extends Item
{

    // Fields
    private String rating;
    private int runtime;
    
    
    // Constructors
    DVD( String t, String a, int y, String r, int rt ) {
        super( t, a, y, true );
        rating = r;
        runtime = rt;
    }
    
    // Methods
    public String getRating() { return rating; }
    public int getRuntime() { return runtime; }
    public String toString() { return "The DVD " + super.toString(); }


}
