package Networking;

import process.Book;
import process.IssuedBook;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Client {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 12345;

    public static boolean validateUser(String role, String username, String password) {
        Socket socket = null;
        ObjectOutputStream out = null;
        ObjectInputStream in = null;

        try {
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            String request = "validateUser," + role + "," + username + "," + password;
            out.writeObject(request);
            out.flush();

            String response = (String) in.readObject();
            return "true".equals(response);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;

        }
        finally {
            try {
                if (in != null) in.close();
            } catch (IOException ignored) {}
            try {
                if (out != null) out.close();
            } catch (IOException ignored) {}
            try {
                if (socket != null) socket.close();
            } catch (IOException ignored) {}
        }
    }

    public static boolean addUser(String role, String username, String password) {
        Socket socket = null;
        ObjectOutputStream out = null;
        ObjectInputStream in = null;

        try {
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            String request = "addUser," + role + "," + username + "," + password;
            out.writeObject(request);
            out.flush();

            String response = (String) in.readObject();
            return "success".equals(response);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException ignored) {}
            try {
                if (out != null) out.close();
            } catch (IOException ignored) {}
            try {
                if (socket != null) socket.close();
            } catch (IOException ignored) {}
        }
    }

    public static boolean addBook(String id, String title, String author, String category,String hyperlink) {
        Socket socket = null;
        ObjectOutputStream out = null;
        ObjectInputStream in = null;

        try {
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            String request = "addBook," + id + "," + title + "," + author + ","+category+"," + hyperlink;
            out.writeObject(request);
            out.flush();

            String response = (String) in.readObject();
            return "success".equals(response);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException ignored) {}
            try {
                if (out != null) out.close();
            } catch (IOException ignored) {}
            try {
                if (socket != null) socket.close();
            } catch (IOException ignored) {}
        }
    }

    public static boolean deleteBook(String id) {
        Socket socket = null;
        ObjectOutputStream out = null;
        ObjectInputStream in = null;

        try {
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            String request = "deleteBook," + id;
            out.writeObject(request);
            out.flush();

            String response = (String) in.readObject();
            return "success".equals(response);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException ignored) {}
            try {
                if (out != null) out.close();
            } catch (IOException ignored) {}
            try {
                if (socket != null) socket.close();
            } catch (IOException ignored) {}
        }
    }

    public static List<Book> getAllBooks() {
        Socket socket = null;
        ObjectOutputStream out = null;
        ObjectInputStream in = null;

        try {
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            String request = "getAllBooks";
            out.writeObject(request);
            out.flush();

            Object obj = in.readObject();
            if (obj instanceof List<?>) {
                return (List<Book>) obj;
            } else {
                System.out.println("Unexpected response type");
                return new ArrayList<>();
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();

        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException ignored) {}
            try {
                if (out != null) out.close();
            } catch (IOException ignored) {}
            try {
                if (socket != null) socket.close();
            } catch (IOException ignored) {}
        }
    }

    public static List<Book> getBooksByCategory(String category) {
        Socket socket = null;
        ObjectOutputStream out = null;
        ObjectInputStream in = null;

        try {
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            String request = "getBooksByCategory,"+category;
            out.writeObject(request);
            out.flush();

            Object obj = in.readObject();
            if (obj instanceof List<?>) {
                return (List<Book>) obj;
            } else {
                System.out.println("Unexpected response type");
                return new ArrayList<>();
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();

        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException ignored) {}
            try {
                if (out != null) out.close();
            } catch (IOException ignored) {}
            try {
                if (socket != null) socket.close();
            } catch (IOException ignored) {}
        }
    }

    public static List<IssuedBook> getIssuedBooks() {
        Socket socket = null;
        ObjectOutputStream out = null;
        ObjectInputStream in = null;

        try {
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            String request = "getIssuedBooks";
            out.writeObject(request);
            out.flush();

            Object obj = in.readObject();
            if (obj instanceof List<?>) {
                return (List<IssuedBook>) obj;
            } else {
                System.out.println("Unexpected object type");
                return new ArrayList<>();
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();

        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException ignored) {}
            try {
                if (out != null) out.close();
            } catch (IOException ignored) {}
            try {
                if (socket != null) socket.close();
            } catch (IOException ignored) {}
        }
    }


    public static boolean returnIssuedBook(String id) {
        Socket socket = null;
        ObjectOutputStream out = null;
        ObjectInputStream in = null;

        try {
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            String request = "returnBook," + id;
            out.writeObject(request);
            out.flush();

            String response = (String) in.readObject();
            return "success".equals(response);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException ignored) {}
            try {
                if (out != null) out.close();
            } catch (IOException ignored) {}
            try {
                if (socket != null) socket.close();
            } catch (IOException ignored) {}
        }
    }


    public static boolean addIssuedBook(String id, String title, String author, String userName, String date) {
        Socket socket = null;
        ObjectOutputStream out = null;
        ObjectInputStream in = null;

        try {
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            String request = "addIssuedBook," + id + "," + title + "," + author + "," + userName+","+date;
            out.writeObject(request);
            out.flush();

            String response = (String) in.readObject();
            return "success".equals(response);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException ignored) {}
            try {
                if (out != null) out.close();
            } catch (IOException ignored) {}
            try {
                if (socket != null) socket.close();
            } catch (IOException ignored) {}
        }
    }

}
