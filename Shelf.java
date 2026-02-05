public class Shelf
{
    private Item[] items;
    private String label;
    private int nextSlot;
    
    /**
     * Constructor for objects of class Shelf
     */
    public Shelf(String l, int c)
    {
        label = l;
        items = new Item[c];
        nextSlot = 0;
    }
    
    public boolean addItem(Item i) {
        if (nextSlot == items.length) { return false; }
        items[nextSlot] = i;
        nextSlot++;
        return true;
    }
    
    public Item[] getAllItems() { 
      
        if ( nextSlot == 0 ) return new Item[0];
        Item[] r = new Item[nextSlot];
        for( int i=0; i < nextSlot; i++ ) {
            r[i] = items[i];
        }
        return r; 
    }
    
    public int numberOfItems() { return nextSlot; };
    
    public void purgeAll() { 
        items = new Item[ items.length ];
        nextSlot = 0;
    }
    
    public String getLabel() { return label; }
    
    public boolean removeItem( Item item ) {
        //boolean r = false;
        int i = 0;
        while( i < nextSlot && !items[i].equals(item) ) { i++; }
        if ( i == nextSlot ) return false; // item not on shelf
        while( i < nextSlot-1 ) {
            //r = true;
            items[i] = items[i+1];
            i++;
        }
        //if( nextSlot == items.length ) { items[i] = null; };
        items[i] = null;
        nextSlot--;
        return true;
        //return r;
    }
    
    public int capacity() { return items.length; }
    
    public String toString() { return "Shelf: " + getLabel(); }
}