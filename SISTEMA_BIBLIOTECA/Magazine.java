package SISTEMA_BIBLIOTECA;

public class Magazine extends LibraryItem {
    private int issueNumber; 

    public Magazine(String title, String author, int publicationYear, int issueNumber) {
        super(title, author, publicationYear);
        this.issueNumber = issueNumber;
    }

    public void flipPages() {
        System.out.println("Flipping through magazine: " + title + " Issue: " + issueNumber);
    }

    @Override
    public void borrow() {
        System.out.println("Magazine borrowed: " + title);
    }

    @Override
    public void returnItem() {
        System.out.println("Magazine returned: " + title);
    }
}

