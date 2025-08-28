package process;

import java.io.Serializable;

public class IssuedBook implements Serializable {
    private String bookId;
    private String title;
    private String author;
    private String userName;
    private String date;
    public IssuedBook(String bookId,String title,String author,String userName,String date)
    {
        this.bookId=bookId;
        this.title=title;
        this.author=author;
        this.userName=userName;
        this.date=date;
    }

    public String getBookId() {return bookId;}

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getUserName() {return userName;}

    public String getDate() {
        return date;
    }


    public String toFileString() {
        return bookId + "," + title + "," + author+","+userName + "," + date;
    }


}
