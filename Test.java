public class Test {
    public static void main(String[] args) {
        Library library = new Library("Central City Library");

        Author a1 = new Author("Sigmund", "Freud");
        Author a2 = new Author("Fyodor", "Dostoevsky");
        Author a3 = new Author("George", "Orwell");

        Book b1 = new Book("The Interpretation of Dreams", 101);
        Book b2 = new Book("Civilization and Its Discontents", 102);
        Book b3 = new Book("Crime and Punishment", 103);
        Book b4 = new Book("The Brothers Karamazov", 104);
        Book b5 = new Book("1984", 105);
        Book b6 = new Book("Animal Farm", 106);

        a1.addBook(b1);
        a1.addBook(b2);
        a2.addBook(b3);
        a2.addBook(b4);
        a3.addBook(b5);
        a3.addBook(b6);

        library.addAuthor(a1);
        library.addAuthor(a2);
        library.addAuthor(a3);

        library.listAllBooks();
    }
}
