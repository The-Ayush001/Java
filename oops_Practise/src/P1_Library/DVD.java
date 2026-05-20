package P1_Library;

public class DVD extends LibraryItem{
    protected int durationInSec;

    //constructure
    DVD(String itemID, String title, String author, int durationInSec){
        super(itemID, title, author);
        this.durationInSec = durationInSec;
    }

    public void display(){
        super.display();
        System.out.println("duration in Sec: "+ durationInSec);
    }
}
