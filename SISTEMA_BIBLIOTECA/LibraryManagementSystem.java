package SISTEMA_BIBLIOTECA;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Book book = new Book("The Call of Cthulhu", "HP. Lovecraft", 1928, "Horror");
        Magazine magazine = new Magazine("MAD", "MAD Team", 2010, 45);
        DigitalMedia media = new DigitalMedia("War of The Worlds", "Steven Spielberg", 2005, "MP3");

        LibraryItem[] items = {book, magazine, media};

        for (LibraryItem item : items) {
            item.displayInfo();
            item.borrow();
            item.returnItem();

            if (item instanceof Book) {
                ((Book) item).readSample();
            } else if (item instanceof Magazine) {
                ((Magazine) item).flipPages();
            } else if (item instanceof DigitalMedia) {
                ((DigitalMedia) item).play();
            }

            System.out.println("-------");
        }
    }
}

