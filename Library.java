import java.util.*;

public class Library
{

    // Fields
    private List<Shelf> shelves;
    private List<Person> persons;
    private List<CheckoutRecord> checkouts;
    private String name;

    private static final int SHELF_SIZE=40;

    // Constructors
    Library(String n) {
        name = n;
        shelves = new ArrayList<Shelf>();
        persons = new ArrayList<Person>();
        checkouts = new ArrayList<CheckoutRecord>();
    }

    // Methods
    public void addPatron(String n, long p, String e) {
        persons.add( new Patron( n, p, e, 2024 ));
    }
    
    public void addLibrarian(String n, long p, String e, String t) {
        persons.add( new Librarian( n, p, e, t ));
    }
    
    public boolean addItem(Item item, String label) {

        for( int i=0; i<shelves.size(); i++ ) {
            if ( shelves.get(i).getLabel().equals(label) ) {
                if ( shelves.get(i).addItem( item ) ) {
                    return true;
                } else { // Shelf is full
                    return false;
                }
            }
        }
        // shelf doesn't exist so add itPositive 
        Shelf s = new Shelf( label, SHELF_SIZE );
        s.addItem( item );
        shelves.add( s );
        return true;
    }

    public boolean addBook( String t, String a, int y, long i, int p, boolean h, String label ) {
        return addItem( new Book(t,a,y,i,p,h), label);
    }
    public boolean addDVD( String t, String a, int y, String r, int rt, String label ) {
        return addItem( new DVD(t,a,y,r, rt), label);
    }
    public boolean addMagazine( String t, String a, int y, long i, int p, int f, String label ) {
        return addItem( new Magazine(t,a,y,i,p,f), label);
    }

    public Shelf locateItem(Item item) {
        for( Shelf s : shelves ) {
            Item[] temp = s.getAllItems();
            if ( temp != null ) {
                for( Item i : temp ) {
                    if ( i != null && i.equals(item) ) {
                        return s;
                    }
                }
            }
        }
        return null;
    }
    
    public boolean removeItem(Item item) { 
        Shelf s = locateItem( item );
        if ( s != null ) {
            return s.removeItem(item);
        }
        return false;
    }

    
    public ArrayList<Item> findItemByCreator( String c ) {
        ArrayList<Item> r = new ArrayList<Item>();
        for( Shelf s : shelves )
            for( Item i : s.getAllItems() )
                if ( i.getCreator().contains( c ) )
                    r.add(i);
        return r;     
    }

    public ArrayList<Item> findItemByTitle( String t ) {
        ArrayList<Item> r = new ArrayList<Item>();
        for( Shelf s : shelves )
            for( Item i : s.getAllItems() )
                if ( i.getTitle().contains( t ) )
                    r.add(i);
        return r;     
    }    

    public boolean removePerson( Person p ) {
        return persons.remove( p );
    }

    public ArrayList<Person> findPersonByName( String n ) {
        ArrayList<Person> output = new ArrayList<Person>();
        for( Person p : persons ) {
            if ( p.getName().equals(n) ) output.add(p);
        }
        return output;
    }

    public Person findPersonByEmail( String e ) {
        for( Person p : persons ) {
            if ( p.getEmail().equals(e) ) return p;
        }
        return null;
    }

    public boolean checkOutItem( Item i, Person p ) {
        if ( ! i.isCheckoutable() ) return false;
        if ( whoHasItem( i ) != null ) return false;
        if ( p instanceof Patron && ! ((Patron)p).getStanding() ) return false;
        if ( removeItem( i ) ) {
            checkouts.add( new CheckoutRecord(i,p));
            return true;
        }
        return false;
    }

    public boolean returnItem(Item item, String label) {
        for ( int i = 0; i < checkouts.size(); i++ ) {
            if ( checkouts.get(i).getItem().equals(item) ) {
                checkouts.remove(i);
                addItem(item,label);
                return true;
            }
        }
        return false;
    }

    public Person whoHasItem(Item item) {
        for ( int i = 0; i < checkouts.size(); i++ ) {
            if ( checkouts.get(i).getItem().equals(item) ) {
                return checkouts.get(i).getPerson();
            }
        }
        return null;
    }

    public List<Item> listCheckouts( Person p ) {
        List<Item> list = new ArrayList<Item>();
        for ( int i = 0; i < checkouts.size(); i++ ) {
            if ( checkouts.get(i).getPerson().equals(p) ) {
                list.add(checkouts.get(i).getItem());
            }
        }
        return list;
    }

    public void printCheckouts() {
        System.out.println("Checkouts:");
        for ( CheckoutRecord c : checkouts ) {
            System.out.println("\t" + c.getItem().getTitle() + " held by " + c.getPerson().getName());
        }
    }
    
    public void printInventory() {
        for ( Shelf s : shelves ) {
            System.out.println("Shelf " + s.getLabel() );
            for ( Item i : s.getAllItems() ) {
                System.out.println("\t" + i.toString());
            }
        }
    }
    
    public void age() {
        for (CheckoutRecord co : checkouts) {
            if ( ! co.age() && co.getPerson() instanceof Patron ) {
                ((Patron)co.getPerson()).setStanding(false);
            }
        }
    }
    
    public void reserveItem(Item i) {
        if ( whoHasItem(i) == null ) {
            i.setCheckoutable(false);
        }
    }
    
    public void resumeItem(Item i) {
        i.setCheckoutable(true);
    }
    
    private List<Item> overallCollection() {
        List<Item> output = new ArrayList<Item>();
        for(Shelf s : shelves) {
            for ( Item i : s.getAllItems() ) {
                output.add(i);
            }
        }
        for(CheckoutRecord co : checkouts) {
            output.add( co.getItem() );
        }
        return output;
    }
    
    public List<Item> fuzzySearch(String s) {
        List<Item> output = new ArrayList<Item>();
        if ( s == null ) return output;
        for ( Item i : overallCollection() ) {
            if ( i.getTitle().contains(s) || i.getCreator().contains(s) || ("" + i.getYear()).contains(s) ) {
                output.add(i);
            } else if ( i instanceof Magazine && ("" + ((Magazine)i).getFrequency()).contains(s)  ) {
                output.add(i);
            } else if ( i instanceof Book && ( ("" + ((Book)i).getISBN()).contains(s) || ("" + ((Book)i).getPages()).contains(s) ) ) {
                output.add(i);
            } else if ( i instanceof DVD && ( ((DVD)i).getRating().contains(s) || ("" + ((DVD)i).getRuntime()).contains(s) )  ) {
                output.add(i);
            }
        }
        return output;
    }
    
    private List<Book> filterBook(List<Item> list) {
        List<Book> output = new ArrayList<Book>();
        for( Item i : list ) {
            if ( i instanceof Book ) {
                output.add((Book)i);
            }
        }
        return output;
    }
    private List<Magazine> filterMagazine(List<Item> list) {
        List<Magazine> output = new ArrayList<Magazine>();
        for( Item i : list ) {
            if ( i instanceof Magazine ) {
                output.add((Magazine)i);
            }
        }
        return output;
    }    
    private List<DVD> filterDVD(List<Item> list) {
        List<DVD> output = new ArrayList<DVD>();
        for( Item i : list ) {
            if ( i instanceof DVD ) {
                output.add((DVD)i);
            }
        }
        return output;
    }   
    private Shelf findShelfByLabel(String label) {
        for( Shelf s : shelves ) {
            if (s.getLabel().equals(label)) {
                return s;
            }
        }
        return null;
    }
}
