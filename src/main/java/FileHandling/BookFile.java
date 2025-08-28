package FileHandling;

import java.io.*;
import java.util.ArrayList;
import java.util.List;



import process.Book;

public class BookFile {
    private static final String FILE_NAME = "D:\\Library_management\\data\\books";

    synchronized public static boolean addBook(Book book) {
        if(doesBookExist(book.getId())) return false;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(book.toFileString());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return true;
    }


    synchronized public static List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    Book book = new Book(parts[0], parts[1], parts[2], parts[3], parts[4]);
                    books.add(book);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return books;
    }


    synchronized public static List<Book> getBooksByCategory(String category) {
        List<Book> books = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5 && parts[3].equals(category)) {
                    Book book = new Book(parts[0], parts[1], parts[2], parts[3], parts[4]);
                    books.add(book);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return books;
    }


    synchronized public static boolean deleteBook(String bookId) {
        List<Book> books = getAllBooks();
        boolean found = false;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Book book : books) {
                if (!book.getId().equals(bookId)) {
                    writer.write(book.toFileString());
                    writer.newLine();
                }
                else found=true;
            }
            return found;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    synchronized public static boolean doesBookExist(String bookId) {
        List<Book> books = getAllBooks();
        for (Book book : books)
        {
            if(book.getId().equals(bookId)) return true;
        }
        return false;
    }
}


