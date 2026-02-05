public class Book extends Item
{

    // Fields
    private long isbn;
    private int pages;
    private boolean hardback;
    
    
    // Constructors
    Book( String t, String a, int y, long i, int p, boolean h ) {
        super( t, a, y, true );
        isbn = i;
        pages = p;
        hardback = h;
    }
    
    // Methods
    public long getISBN() { return isbn; }
    public int getPages() { return pages; }
    public boolean isHardback() { return hardback; }
    public String toString() { return "The book " + super.toString(); }


}
