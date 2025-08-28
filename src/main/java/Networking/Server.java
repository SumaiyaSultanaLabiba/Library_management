package Networking;

import FileHandling.BookFile;
import FileHandling.IssuedFile;
import FileHandling.UserFile;
import process.Book;
import process.IssuedBook;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;

public class Server {
    public static void main(String[] args) {
        final int PORT = 12345;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started. Listening on port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket);

                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket clientSocket) {
        ObjectOutputStream out = null;
        ObjectInputStream in = null;

        try {
            out = new ObjectOutputStream(clientSocket.getOutputStream());
            out.flush();

            in = new ObjectInputStream(clientSocket.getInputStream());

            String request = (String) in.readObject();
            System.out.println("Received: " + request);

            String[] parts = request.split(",");
            String action = parts[0];

            if ("validateUser".equals(action)) {
                String role = parts[1];
                String username = parts[2];
                String password = parts[3];

                boolean valid = UserFile.validateUser(role, username, password);
                out.writeObject(valid ? "true" : "false");
                out.flush();

            } else if ("addUser".equals(action)) {
                String role = parts[1];
                String username = parts[2];
                String password = parts[3];
                UserFile.addUser(role, username, password);
                out.writeObject("success");
                out.flush();

            } else if ("addBook".equals(action)) {
                String id = parts[1];
                String title = parts[2];
                String author = parts[3];
                String category=parts[4];
                String hyperlink = parts[5];
                if(BookFile.addBook(new Book(id, title, author, category,hyperlink))) out.writeObject("success");
                else out.writeObject("fail");
                out.flush();

            } else if ("deleteBook".equals(action)) {
                String id = parts[1];
                if(BookFile.deleteBook(id)) out.writeObject("success");
                else out.writeObject("fail");
                out.flush();

            } else if ("getAllBooks".equals(action)) {
                List<Book> books = BookFile.getAllBooks();
                out.writeObject(books);
                out.flush();

            } else if ("getBooksByCategory".equals(action)) {
                String category = parts[1];
                List<Book> books = BookFile.getBooksByCategory(category);
                out.writeObject(books);
                out.flush();

            } else if ("getIssuedBooks".equals(action)) {
                List<IssuedBook> books = IssuedFile.getAllIssuedBooks();
                out.writeObject(books);
                out.flush();

            }
            else if ("returnBook".equals(action)) {
                String id = parts[1];
                boolean success = IssuedFile.returnIssuedBook(id);
                out.writeObject(success ? "success" : "failure");
                out.flush();
            }
            else if ("addIssuedBook".equals(action)) {
                String id = parts[1];
                String title = parts[2];
                String author = parts[3];
                String  username = parts[4];
                String date=parts[5];
                if(IssuedFile.addIssuedBook(new IssuedBook(id, title, author,username,date))) out.writeObject("success");
                else out.writeObject("failed");
                out.flush();
            }

            else {
                out.writeObject("Unknown action");
                out.flush();
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException ignored) {}
            try {
                if (out != null) out.close();
            } catch (IOException ignored) {}
            try {
                clientSocket.close();
            } catch (IOException ignored) {}
        }
    }
}
