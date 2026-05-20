package P1_Library;

public class Magazine extends LibraryItem{
    protected String issueNumber;

    //constructure
    Magazine(String itemID, String title, String author, String issueNumber){
        super(itemID, title, author);
        this.issueNumber = issueNumber;
    }

    public void display(){
        super.display();
        System.out.println("Issue Number: "+ issueNumber);
    }
}
