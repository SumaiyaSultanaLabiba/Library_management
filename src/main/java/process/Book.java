package process;

import java.io.Serializable;

public class Book implements Serializable {
    private String id, title, author, category, hyperlink;
    // private int bookNo;

    public Book(String id, String title, String author, String category,String hyperlink) {
        this.id = id; this.title = title; this.author = author; this.category=category; this.hyperlink=hyperlink;
        ////this.bookNo=bookNo;
    }

    public String getId() {return id; }
    public String getTitle() {return title; }
    public String getAuthor() {return author; }
    public String getCategory() {return category; }
    public String getHyperlink() {return hyperlink; }
   // public int getBookNo(){return bookNo}
    public String toFileString() {return id + "," + title + "," + author+","+category + "," + hyperlink;}
}
