package domain;

import java.util.Date;

/**
 *
 * @author Victor Cardoso
 */
public class Article {
    public String title;
    public String author;
    public Date publishDate;
    
    public Article (String title, String author, Date publishDate) {
        this.title = title;
        this.author = author;
        this.publishDate = publishDate;
    }
}
