package P1_Library;

public class LibraryItem {
    private String itemID;
    private String title;
    private String author;
    private boolean isCheckOut;

    //constructure
    LibraryItem(String itemID, String title, String author){
        this.itemID = itemID;
        this.title = title;
        this.author = author;
        this.isCheckOut = false;
    }

    protected void checkout(){
        if(!isCheckOut){
            isCheckOut = true;
            System.out.println(title + " has been checked out.");
        }else{
            System.out.println(title + " is already checked out.");
        }
    }

    protected void returnItem(){
        if(isCheckOut){
            isCheckOut = false;
            System.out.println(title + " has been returned.");
        }else{
            System.out.println(title + " was not checked out.");
        }
    }
    protected void display(){
        System.out.println("ID: " + itemID + ", Title: " + title + ", Author: " + author);
    }
}
