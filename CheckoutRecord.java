public class CheckoutRecord
{
    private Item item;
    private Person person;
    private int daysRemaining;
    
    public CheckoutRecord(Item i, Person p)
    {
        item = i;
        person = p;
        daysRemaining = 1;
        renew();
        daysRemaining--;
    }

    public Item getItem() { return item; }
    public Person getPerson() { return person; }
    public int getDaysRemaining() { return daysRemaining; }
    public boolean renew() { 
        if (daysRemaining <= 0 ) return false;
        if ( person instanceof Librarian ) { daysRemaining += 30; }
        else if ( person instanceof Patron ) { daysRemaining += 14; }
        else { daysRemaining += 1; }   
        return true;
    }
    
    public boolean age() {
        if (daysRemaining > 0) {
            daysRemaining--;
            return true;
        }
        return false;
        
    }
}
