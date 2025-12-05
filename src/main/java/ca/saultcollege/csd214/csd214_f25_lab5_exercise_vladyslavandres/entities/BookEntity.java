package ca.saultcollege.csd214.csd214_f25_lab5_exercise_vladyslavandres.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("BOOK")
public class BookEntity extends ProductEntity {

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private String title;


    public BookEntity() {}


    public BookEntity(String name, java.math.BigDecimal price, String author, String title, Integer qty) {
        setName(name);
        setPrice(price);
        setAuthor(author);
        setTitle(title);
        setQuantityInStock(qty);
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}
