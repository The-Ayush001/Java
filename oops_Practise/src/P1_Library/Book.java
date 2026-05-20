package P1_Library;

public class Book extends LibraryItem{
    protected String ISBN;

    //constructure
    Book(String itemID, String title, String author, String ISBN){
        super(itemID,title,author);
        this.ISBN = ISBN;
    }

    public void display(){
        super.display();
        System.out.println("ISBN: "+ ISBN);
    }
}
