package SISTEMA_BIBLIOTECA;

public class Book extends LibraryItem {

    private String genre; 

    public Book(String title, String author, int publicationYear, String genre) {

        super(title, author, publicationYear);

        this.genre = genre;
    }

    public void readSample() {

        System.out.println("Reading a sample of the book: " + title + " Genre: " + genre);

    }

    @Override
    public void borrow() {

        System.out.println("Book borrowed: " + title);

    }

    @Override
    public void returnItem() {

        System.out.println("Book returned: " + title);
        
    }
}
