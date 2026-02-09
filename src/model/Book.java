package model;

import java.util.Objects;

public class Book {
    private String ISBN;
    private String title;
    private String author;
    private String year;
    private Long qtd;

    // Getters
    public String getISBN() {
        return ISBN;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getYear() {
        return year;
    }

    public Long getQtd() {
        return qtd;
    }

    // Setters
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void setQtd(Long qtd) {
        this.qtd = qtd;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book livro = (Book) o;
        return Objects.equals(ISBN, livro.ISBN) && Objects.equals(title, livro.title) && Objects.equals(author, livro.author) && Objects.equals(year, livro.year) && Objects.equals(qtd, livro.qtd);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ISBN, title, author, year, qtd);
    }

    @Override
    public String toString() {
        return "===========" + this.getTitle() + "===========" + "\n" +
                "ISBN: " + this.getISBN() + "\n" +
                "Author: " + this.getAuthor() + "\n" +
                "Year: " + this.getYear() + "\n" +
                "Quantity: " + this.getQtd() + "\n";
    }
}
