import java.util.ArrayList;
import java.util.List;

public class Library {
    private String libraryName;
    private List<Author> authors;

    public Library(String libraryName) {
        this.libraryName = libraryName;
        this.authors = new ArrayList<>();
    }

    public void addAuthor(Author author) {
        this.authors.add(author);
        System.out.println("-> Author " + author.getName() + " " + author.getSurname() + " was added to " + libraryName);
    }

    public void listAllBooks() {
        System.out.println("\n===== " + libraryName + " Book Report (Total Authors: " + authors.size() + ") =====");

        if (authors.isEmpty()) {
            System.out.println("No authors in the library yet.");
            return;
        }

        for (Author author : authors) {
            System.out.println("\n[Author]: " + author.getName() + " " + author.getSurname());
            if (author.getBooks().isEmpty()) {
                System.out.println("   -> This author has no registered books.");
            } else {
                for (Book book : author.getBooks()) {
                    System.out.println("   -> " + book);
                }
            }
        }
    }

    public String getLibraryName() {
        return libraryName;
    }
}
