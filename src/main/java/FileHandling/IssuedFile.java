package FileHandling;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import process.IssuedBook;

public class IssuedFile {
    private static final String FILE_NAME = "D:\\Library_management\\data\\issuedbooks";


    synchronized public static boolean addIssuedBook(IssuedBook issuedBook) throws IOException {
        if(BookFile.doesBookExist(issuedBook.getBookId()) && !IssuedFile.isBookIssued(issuedBook.getBookId())){
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));
        writer.write(issuedBook.toFileString());
        writer.newLine();
        writer.close();
        return true;}
        return false;
    }


    synchronized public static List<IssuedBook> getAllIssuedBooks() throws IOException {
        List<IssuedBook> issuedBooks = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return issuedBooks;
        }

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length == 5) {
                issuedBooks.add(new IssuedBook(parts[0], parts[1], parts[2], parts[3], parts[4]));
            }
        }
        reader.close();
        return issuedBooks;
    }


    synchronized public static boolean isBookIssued(String bookId) throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return false;
        }

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts[0].equals(bookId)) {
                reader.close();
                return true;
            }
        }
        reader.close();
        return false;
    }

    synchronized public static boolean returnIssuedBook(String bookId) throws IOException {
        List<IssuedBook> books = getAllIssuedBooks();
        boolean found = false;

        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
        for (IssuedBook book : books) {
            if (book.getBookId().equals(bookId)) {
                found = true;
                continue;
            }
            writer.write(book.toFileString());
            writer.newLine();
        }
        writer.close();
        return found;
    }
}
