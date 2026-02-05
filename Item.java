public class Item
{

    // Fields
    private String title, creator;
    private int year;
    private boolean checkoutable;
    
    // Constructors
    Item( String t, String c, int y, boolean o ) {
        title = t;
        creator = c;
        year = y;
        checkoutable = o;
    }
    
    // Methods
    public String getTitle() { return title; }
    public String getCreator() { return creator; }
    public int getYear() { return year; }
    public boolean isCheckoutable() { return checkoutable; }
    public void setCheckoutable(boolean b) { checkoutable = b; }
    public String toString() { return getTitle() + " by " + getCreator() + " from " + getYear();}

    public boolean equals(Object o) {
        return ( o instanceof Item && o.getClass().equals(getClass()) &&
                 getTitle().equals( ((Item)o).getTitle()) && 
                 getCreator().equals( ((Item)o).getCreator()) &&
                 getYear() == ((Item)o).getYear() );
    }
}