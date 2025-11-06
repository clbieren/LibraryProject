import java.util.ArrayList;
import java.util.List;

public class Author {
    private String name;
    private String surname;
    private List<Book> books;
    private static int totalAuthorCount = 0;

    public Author(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.books = new ArrayList<>();
        totalAuthorCount++;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSurname() {
        return surname;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }
    public List<Book> getBooks() {
        return books;
    }

    public void addBook(Book newBook) {
        this.books.add(newBook);
        System.out.println(newBook.getTitle() + " was added to author " + this.name + " " + this.surname);
    }

    public void showBooks() {
        System.out.println("\n------ " + this.name + " " + this.surname + " ------");
        if (books.isEmpty()) {
            System.out.println("No books added yet!");
        } else {
            for (Book book : books) {
                System.out.println("-> " + book);
            }
        }
    }

    public static int getTotalAuthorCount() {
        return totalAuthorCount;
    }
}
