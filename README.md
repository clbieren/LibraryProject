# 📚 Simple Library Management System (Java OOP Example)

This project provides a straightforward **Object-Oriented Programming (OOP)** example in Java, modeling a basic library system with clear relationships between **Authors** and **Books**. It is primarily designed for Java beginners seeking practical experience with core OOP concepts such as **encapsulation**, **composition**, and effective **class design**.

## ✨ Features

* **Author and Book Management:** Functionality to add authors and associate books with them.
* **Listing Capability:** Ability to list all books currently cataloged in the library.
* **Metric Tracking:** Utilization of `static` variables to track the total number of authors and books.
* **Beginner-Friendly OOP:** Demonstrates fundamental and sound OOP practices suitable for educational purposes.

## 🎯 Learning Goals

This project is an excellent practice ground for beginners to master the following concepts:

1.  **Class and Object Creation:** Modeling real-world entities (e.g., `Author`, `Book`) into functional classes.
2.  **Using Collections:** Storing and managing collections of objects using `java.util.List` (e.g., `ArrayList`).
3.  **Managing Object Relationships:** Implementing methods to handle relationships between objects, such as a Book belonging to an Author (**Composition**).
4.  **Static Variables:** Understanding and utilizing the `static` keyword for class-level data (e.g., counting total instances).
5.  **Encapsulation:** Applying access modifiers (`private`, `public`) and using `getter`/`setter` methods to protect data integrity.

## ⚙️ Installation & Running

This is a standard Java SE application that requires no external libraries.

1.  **Clone the Repository:**
    ```bash
    git clone [YOUR_REPO_ADDRESS_HERE]
    cd library-system
    ```

2.  **Compile the Source Files:**
    Navigate to the project directory and compile all Java files:
    ```bash
    javac *.java
    ```

3.  **Run the Main Program:**
    Execute the main class, `Test.java`:
    ```bash
    java Test
    ```

---

## 📖 Example Authors & Sample Output

The `Test.java` file initializes a few example authors and books to showcase the system's functionality immediately.

| Author | Book Examples |
| :--- | :--- |
| Sigmund Freud | *The Interpretation of Dreams* |
| Carl Jung | *Man and His Symbols* |
| Albert Einstein | *Relativity and Other Essays* |

### Console Output Example:

```css
The Interpretation of Dreams was successfully added to author Sigmund Freud
-> Author Sigmund Freud was added to the Central City Library System.
Man and His Symbols was successfully added to author Carl Jung
-> Author Carl Jung was added to the Central City Library System.
Relativity and Other Essays was successfully added to author Albert Einstein
-> Author Albert Einstein was added to the Central City Library System.

--- All Books in Library Catalog ---
1. Book: The Interpretation of Dreams (Author: Sigmund Freud)
2. Book: Man and His Symbols (Author: Carl Jung)
3. Book: Relativity and Other Essays (Author: Albert Einstein)

--- Library Metrics ---
Total Number of Authors: 3
Total Number of Books: 3
