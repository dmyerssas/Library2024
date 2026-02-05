import java.util.List;
import java.util.ArrayList;

public abstract class Tests
{
    private static String AtoS(Object[] os) {
        if ( os == null ) return("<null>");
        String output = "[ ";
        for (Object ob : os) {
            if (ob!= null) {output += ob.toString() + ", ";}
            else { output += "null, " ;}
        }
        return output + "]";
    }

    /**
     * Part 1 - Full test
     */
    public static void testPart1Items() {
        System.out.println("Testing Item:");
        Item i = new Item("MyFunTitle", "MyFunCreator", 1999, true);
        System.out.println("\tTitle is MyFunTitle?: " + i.getTitle());
        System.out.println("\tCreator is MyFunCreator?: " + i.getCreator());
        System.out.println("\tYear is 1999?: " + i.getYear());
        System.out.println("\tCheckoutable is true?: " + i.isCheckoutable());
        i.setCheckoutable(false);
        System.out.println("\tCheckoutable is false?: " + i.isCheckoutable());
        System.out.println("\ttoString() looks good?: " + i.toString());
        Item i2 = new Item("MyFunTitle", "MyFunCreator", 1999, false);
        System.out.println("\tItems equal is true?: " + i.equals(i2));
        Item i3 = new Item("MyFunTitle", "MyFunCreator", 2999, false);
        System.out.println("\tItems equal is false?: " + i.equals(i3));
        Object o = new Object();
        System.out.println("\tItems equal is false?: " + i.equals(o));

        System.out.println("Testing Book:");
        Book b = new Book("MyFunTitle", "MyFunCreator", 1999, 123L, 99, true);
        System.out.println("\tTitle is MyFunTitle?: " + b.getTitle());
        System.out.println("\tBook checkoutable is true?: " + b.isCheckoutable() );
        System.out.println("\tISBN is 123?: " + b.getISBN());
        System.out.println("\tPages is 99?: " + b.getPages());
        System.out.println("\tHardback is true?: " + b.isHardback());
        System.out.println("\ttoString() looks good?: " + b.toString());
        System.out.println("\tBook equals Item is false?: " + b.equals(i));

        System.out.println("Testing Magazine:");
        Magazine m = new Magazine("MyFunTitle", "MyFunCreator", 1999, 123L, 99, 6);
        System.out.println("\tTitle is MyFunTitle?: " + m.getTitle());
        System.out.println("\tISBN is 123?: " + m.getISBN());
        System.out.println("\tHardback is false?: " + m.isHardback());
        System.out.println("\tFrequency is 6?: " + m.getFrequency());
        System.out.println("\ttoString() looks good?: " + m.toString());
        System.out.println("\tBook equals Item is false?: " + m.equals(i));

        System.out.println("Testing DVD:");
        DVD d = new DVD("MyFunTitle", "MyFunCreator", 1999, "PG", 99);
        System.out.println("\tTitle is MyFunTitle?: " + d.getTitle());
        System.out.println("\tDVD checkoutable is true?: " + d.isCheckoutable() );
        System.out.println("\tRating is PG?: " + d.getRating());
        System.out.println("\tRuntime is 99?: " + d.getRuntime());
        System.out.println("\ttoString() looks good?: " + d.toString());
        System.out.println("\tDVD equals Item is false?: " + d.equals(i)); 

        System.out.println("Done.");        
    }

    public static void testPart1Persons() {
        System.out.println("Testing Patron:");
        Patron p = new Patron("MyName", 3028675309L, "user@host.com", 1999);
        System.out.println("\tName is MyName?: " + p.getName());
        System.out.println("\tPhone is 3028675309: " + p.getPhone());
        System.out.println("\tEmail is user@host.com?: " + p.getEmail());
        System.out.println("\tMemberSince is 1999?: " + p.getMemberSince());
        System.out.println("\tGoodStanding is true?: " + p.getStanding());
        p.setName("Joy");
        p.setPhone(3025551212L);
        p.setEmail("joy@standrews-de.org");
        p.setStanding(false);
        System.out.println("\tName is Joy?: " + p.getName());
        System.out.println("\tPhone is 3025551212: " + p.getPhone());
        System.out.println("\tEmail is joy@standrews-de.org?: " + p.getEmail());
        System.out.println("\tGoodStanding is false?: " + p.getStanding());
        System.out.println("\ttoString() looks good?: " + p.toString());

        System.out.println("Testing Librarian:");
        Librarian l = new Librarian("Mrs. Myers", 3028675309L, "lmyers@standrews-de.org", "Chief");
        System.out.println("\tName is Mrs. Myers?: " + l.getName());
        System.out.println("\tJobTitle is Chief?: " + l.getJobTitle());
        l.setJobTitle("Master Chief");
        System.out.println("\tJobTitle is Master Chief?: " + l.getJobTitle());

        System.out.println("Testing Hierarchy:");
        Person p1 = p;
        Person p2 = l;
        System.out.println("\tName is Joy?: " + p1.getName());
        System.out.println("\tName is Mrs. Myers?: " + p2.getName());

        System.out.println("Done.");
    }

    public static Shelf testShelf() {
        System.out.println("Testing Shelf:");
        Item c2,c3,c4,c1 = new Book("Dune", "Frank Herbert", 1965, 123L, 99, true);
        c2 = new Book("The Forever War", "Joe Haldeman", 1974, 234L, 238942934, true);
        c3 = new Book("Stranger in a Strange Land", "Robert Heinlein", 1961, 345L, 238942934, false);
        c4 = new Book("Hyperion", "Dan Simmons", 1989, 456L, 242934, false);
        Shelf s1 = new Shelf( "s1", 4 );
        s1.addItem( new Book("","",0,0L,0,false));
        s1.purgeAll();
        System.out.println("\tNumber of items is 0?: " + s1.numberOfItems() );
        s1.addItem(c1);
        s1.addItem(c2);

        System.out.println("\t\tBooks on shelf: " + AtoS(s1.getAllItems()));
        System.out.println("\tCapacity is 4?: " + s1.capacity());
        System.out.println("\tNumber of Items is 2?: " + s1.numberOfItems());
        s1.addItem(c3);
        s1.addItem(c4);        
        System.out.println("\tLabel is 's1'?: " + s1.getLabel());

        System.out.println("\tAdding book to full shelf is false?: " + s1.addItem( new Book("","",0,0L,0,false)));

        System.out.println("\tRemoving last book: " + s1.removeItem(c4));
        System.out.println("\t\tBooks on shelf: " + AtoS(s1.getAllItems()));
        System.out.println("\tRemoving first book: " + s1.removeItem(c1));
        System.out.println("\t\tBooks on shelf: " + AtoS(s1.getAllItems()));
        System.out.println("\tRemoving garbage book: " + s1.removeItem(new Book("","",0,0L,0,false)));
        System.out.println("\t\tBooks on shelf: " + AtoS(s1.getAllItems()));

        System.out.println("\tgetAllItems returns copy instead of reference: " + (s1.getAllItems().toString().equals(s1.getAllItems().toString()) ? "NO" : "YES"));

        return s1;
    }

    public static void testCheckoutRecord() {
        Item it = new Book("Dune", "Frank Herbert", 1965, 123L, 99, true);
        Person l = new Librarian("Mrs. Myers", 3028675309L, "lmyers@standrews-de.org", "Chief");
        Person p = new Patron("Joy", 3028675309L, "joy@standrews-de.org", 1999);
        CheckoutRecord cL = new CheckoutRecord( it, l );
        CheckoutRecord cP = new CheckoutRecord( it, p );
        System.out.println("Testing Checkouts:");
        System.out.println("\tRecord: ( " + cL.getItem().toString() + ", " + cL.getPerson().toString() + ")");
        System.out.println("\tFor Librarian, daysRemaining is 30?: " + cL.getDaysRemaining());
        System.out.println("\tFor Patron, daysRemaining is 14?: " + cP.getDaysRemaining());
        System.out.println("\t\tAging Librarian checkout is true?: " + cL.age());
        System.out.println("\t\tAging Patron checkout is true?: " + cP.age());
        System.out.println("\tFor Librarian, daysRemaining is 29?: " + cL.getDaysRemaining());
        System.out.println("\tFor Patron, daysRemaining is 13?: " + cP.getDaysRemaining());
        System.out.println("\tFor Librarian, renewing is true?: " + cL.renew());
        System.out.println("\tFor Patron, renewing is true?: " + cP.renew());
        System.out.println("\tFor Librarian, daysRemaining is 59?: " + cL.getDaysRemaining());
        System.out.println("\tFor Patron, daysRemaining is 27?: " + cP.getDaysRemaining());        
        for( int i = 0; i < 59; i++ ) cL.age();
        for( int i = 0; i < 27; i++ ) cP.age();
        System.out.println("\t\tAging Librarian checkout is false?: " + cL.age());
        System.out.println("\t\tAging Patron checkout is false?: " + cP.age());
        System.out.println("\tFor Librarian, daysRemaining is 0?: " + cL.getDaysRemaining());
        System.out.println("\tFor Patron, daysRemaining is 0?: " + cP.getDaysRemaining());          
        System.out.println("\tFor Librarian, renewing is false?: " + cL.renew());
        System.out.println("\tFor Patron, renewing is false?: " + cP.renew());    
    }

    /**
     * Library Tests
     */
    public static Library libraryCreationTests() {
        Book n = new Book("Neuromancer", "William Gibson", 1984, 441012035L, 101, true);
        Book m = new Book("Mona Lisa Overdrive", "William Gibson", 1988, 441012036L, 234, true);
        Patron p = new Patron("Orsen Scott Card", 1212555, "osc@scifi.net", 2000);

        Library ireneDuPont = new Library("ireneDupont");
        System.out.println("Adding Neuromancer: ");
        ireneDuPont.addItem( n, "Fiction" );
        System.out.println("Adding Mona Lisa Overdrive: ");
        ireneDuPont.addItem( m, "Fiction" );        
        System.out.println("Adding Count Zero: " ); 
        ireneDuPont.addBook("Count Zero", "William Gibson", 1986, 441012035L, 456, true, "Fiction");
        System.out.println("Adding Snow Crash: " ); 
        ireneDuPont.addBook("Snow Crash", "Neal Stephenson", 2000, 553380958L, 0, true, "Fiction");
        System.out.println("Adding Ender's Game: " ); 
        ireneDuPont.addBook("Ender's Game", "Orson Scott Card", 1985, 765342294L, 12, true, "Fiction");
        System.out.println("Adding Foundation: " ); 
        ireneDuPont.addBook("Foundation", "Isaac Asimov", 1942, 553803719L, 54, true, "Fiction");
        System.out.println("Adding 1984: " ); 
        ireneDuPont.addBook("1984", "George Orwell", 1947, 452284236L, 99, true, "Fiction");        
        System.out.println("Adding 1984 by Dave: " ); 
        ireneDuPont.addBook("1984", "Dave Myers", 1978, 99999999L, 100, true, "Fiction");        
        System.out.println("Adding 1985 by Dave: " ); 
        ireneDuPont.addBook("1985", "Dave Myers", 1978, 99999999L, 101, true, "Fiction");        

        System.out.println("Adding patron Stephen Hawking: "); 
        ireneDuPont.addPatron("Stephen Hawking", 114420555, "hawking@cambridge.edu");
        System.out.println("Adding patron Albert Einstein: "); 
        ireneDuPont.addPatron("Albert Einstein", 85551212, "ae@princeton.edu");
        System.out.println("Adding patron Buckminster Fuller: "); 
        ireneDuPont.addPatron("Buckminster Fuller", 5551212, "carbon@epcott.com");    
        System.out.println("Adding patron Joy McGrath: ");
        ireneDuPont.addPatron("Joy McGrath", 5551212, "joy@standrews-de.org");
        System.out.println("Adding Librarian Lisa Myers: ");
        ireneDuPont.addLibrarian("Lisa Myers", 2851111, "lmyers@standrews-de.org", "Head Librarian");

        return ireneDuPont;
    }

    public static Library libraryCheckoutTests() {
        Library ireneDuPont = libraryCreationTests();
        System.out.println("Creating new book object: ");
        Item c2,c3,c4,c1 = new Book("Dune", "Frank Herbert", 1965, 1L, 99, true);

        System.out.println("Adding new books to library for future tests: "); 
        ireneDuPont.addItem( c1 , "Shelf2" );
        ireneDuPont.addItem( c2 = new Book("The Forever War", "Joe Haldeman", 1974, 238942934L, 101, true), "Shelf2" );
        ireneDuPont.addItem( c3 = new Book("Stranger in a Strange Land", "Robert Heinlein", 1961, 238942934L, 98, false), "Shelf3" );
        ireneDuPont.addItem( c4 = new Book("Hyperion", "Dan Simmons", 1989, 242934L, 12, false), "Shelf4" );  

        // Locate items on shelves
        try {
            System.out.print("Locating Dune - should be shelf2: ");
            System.out.println( ireneDuPont.locateItem(c1) );
        } catch(Exception e) {
            System.out.println("\n** Caught exception during locate:\n" + e.getMessage());
        }

        // Checkout Items to patrons

        try {
            System.out.print("Checking out Dune to Albert Einstein: "); 
            //System.out.println( ireneDuPont.checkOutItem(c1, ireneDuPont.findPersonByName("Albert Einstein")));
            List<Person> aes = ireneDuPont.findPersonByName("Albert Einstein");
            Person ae = aes.get(0);  // will crash if no Alberts found.
            System.out.println( ireneDuPont.checkOutItem(c1, ae) );
            System.out.print("Checking out Forever War to Stephen Hawking: ");            
            System.out.println( ireneDuPont.checkOutItem(c2, ireneDuPont.findPersonByEmail("hawking@cambridge.edu")));
            System.out.print("Checking out Stranger to Albert Einstein: "); 
            System.out.println( ireneDuPont.checkOutItem(c3, ae));
            System.out.print("Checking out Hyperion to Albert Einstein:"); 
            System.out.println( ireneDuPont.checkOutItem(c4, ae));
        }
        catch (Exception e)
        {
            System.out.println("\n** Caught exception during checkout:\n" + e.getMessage());
        }

        // Check to see who has Items
        try {
            System.out.print("Who has Hyperion? : "); 
            System.out.println( ireneDuPont.whoHasItem( c4 ) );
            System.out.print("Who has Forever War? : "); 
            System.out.println( ireneDuPont.whoHasItem( c2 ) );
        }
        catch (Exception e)
        {
            System.out.println("\n** Caught exception during whoHas:\n" + e.getMessage());
        }

        try {
            System.out.println("What items are checked out to Albert Einstein? : ");
            System.out.println(( ireneDuPont.listCheckouts(ireneDuPont.findPersonByEmail("ae@princeton.edu") ) ).toString() );
            System.out.println("What items are checked out to Stephen Hawking? : "); 
            System.out.println( ireneDuPont.listCheckouts(ireneDuPont.findPersonByEmail("hawking@cambridge.edu") ).toString() );
        }
        catch (Exception e)
        {
            System.out.println("\n** Caught exception during listCheckOuts:\n" + e.getMessage());
        }

        try {
            System.out.println("Returning Hyperion: " + 
                ireneDuPont.returnItem( c4, "Shelf2" ) );
        }
        catch (Exception e)
        {
            System.out.println("\n** Caught exception during return item:\n" + e.getMessage());
        }

        try {
            System.out.println("Printing checkout record:");
            ireneDuPont.printCheckouts();
        }
        catch (Exception e)
        {
            System.out.println("\n** Caught exception during return item:\n" + e.getMessage());
        }

        // Test for errors
        try {
            System.out.println("Looking for bogus Item by Title: " + 
                ireneDuPont.findItemByTitle("zzzz"));
        }
        catch (Exception e)
        {
            System.out.println("\n** Caught exception during find bogus item:\n" + e.getMessage());
        }

        try {
            System.out.println("Looking for bogus Patron: " + 
                ireneDuPont.findPersonByName("zzzz"));
        }
        catch (Exception e)
        {
            System.out.println("\n** Caught exception during find bogus patron:\n" + e.getMessage());
        }

        try {
            System.out.println("What items are checked out to Buckminster Fuller (should be empty)? : ");
            System.out.println( ireneDuPont.listCheckouts(ireneDuPont.findPersonByEmail("carbon@epcott.com") ).toString() );
        }
        catch (Exception e)
        {
            System.out.println("\n** Caught exception during checkout list of patron with no items:\n" + e.getMessage());
        }

        try {
            System.out.print("Checkout item already checked out: "); 
            System.out.println( ireneDuPont.checkOutItem(c1, ireneDuPont.findPersonByEmail("ae@princeton.edu") ) );
        }
        catch (Exception e)
        {
            System.out.println("\n** Caught exception during checkout of checked out item:\n" + e.getMessage());
        }

        try {
            System.out.print("Checkout item that is not checkoutable: ");
            Item i;
            ireneDuPont.addItem( i = new Magazine( "Make", "Makezine", 2002, 0L, 64, 4 ), "Periodicals");
            System.out.println( ireneDuPont.checkOutItem(i, ireneDuPont.findPersonByEmail("ae@princeton.edu") ) );
        }
        catch (Exception e)
        {
            System.out.println("\n** Caught exception during checkout of non-checkout item:\n" + e.getMessage());
        }

        ireneDuPont.printInventory();
        //  Add your own tests here

        System.out.println("-----Complete-----");        
        return ireneDuPont;
    }

    public static Library libraryAgingTests() {
        Library ireneDuPont = libraryCreationTests();
        System.out.print("Checking out Neuromancer to Stephen Hawking: ");            
        System.out.println( ireneDuPont.checkOutItem(ireneDuPont.findItemByTitle("Neuromancer").get(0), ireneDuPont.findPersonByEmail("hawking@cambridge.edu")));
        System.out.println("Aging checkouts til standing changes");
        while( ((Patron)ireneDuPont.findPersonByEmail("hawking@cambridge.edu")).getStanding() ) {
            System.out.println("\tNext day...");
            ireneDuPont.age();                
        }
        System.out.print("Checking out Mona Lisa Overdrive to Stephen Hawking (should be false due to standing): ");            
        System.out.println( ireneDuPont.checkOutItem(ireneDuPont.findItemByTitle("Mona Lisa Overdrive").get(0), ireneDuPont.findPersonByEmail("hawking@cambridge.edu")));            

        return ireneDuPont;
    }

    public static Library libraryFuzzyTestGriffin() {
        Library ireneDuPont = libraryCreationTests();

        System.out.println("Adding Griffin's DVD: " );
        ireneDuPont.addDVD("Super DVD", "Gpatty", 2024, "PG", 123, "Fiction");  
        System.out.println("Adding Griffin's Magazine: " );
        ireneDuPont.addMagazine("Super Magzine", "Gpatty", 2024, 173837L,17, 4, "Fiction");  

        System.out.println("Testing Fuzzy Search Of Instances of 1947: " + ireneDuPont.fuzzySearch("1947"));
        System.out.println("Testing Fuzzy Search Of Instances of Dave Myers: " + ireneDuPont.fuzzySearch("Dave Myers"));
        System.out.println("Testing Fuzzy Search Of Instances of 54: " + ireneDuPont.fuzzySearch("54"));
        System.out.println("Testing Fuzzy Search Of Instances of Ender's Game: " + ireneDuPont.fuzzySearch("Ender's Game"));
        System.out.println("Testing Fuzzy Search Of Instances of garbageName: " + ireneDuPont.fuzzySearch("thisWordMeansNothing"));
        System.out.println("Testing Fuzzy Search Of Instances of PG: " + ireneDuPont.fuzzySearch("PG"));
        System.out.println("Testing Fuzzy Search Of Instances of 4: " + ireneDuPont.fuzzySearch("4"));
        System.out.println("Testing null search: " + ireneDuPont.fuzzySearch(null));

        return ireneDuPont;
    }
}
