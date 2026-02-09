package Controller;

import model.Book;
import model.Library;

public class LibraryController {
    Library library = new Library();

    // Adicionar livros
    public String newBook(Book book) {
        return library.addBook(book);
    }

    // Listar livros
    public String listAllBooks() {
        return library.listAllBooks();
    }

    public String listForTitle() {
        return library.listForTitle();
    }

    public String listForAuthor() {
        return library.listForAuthor();
    }

    public String listForYear() {
        return library.listForYear();
    }

    // Buscar por livros
    public String searchForISBN(String panelIsbn) {
        return library.searchForISBN(panelIsbn);
    }

    public String searchForTitle(String title) {
        return library.searchForTitle(title);
    }

    // Emprestar livros
    public String toLendForIsbn(String panelIsbn) {
        return library.toLendForIsbn(panelIsbn);
    }

    public String toLendForTitle(String title) {
        return library.toLendForTitle(title);
    }

    // Devolver livros
    public String toReturnBook(String panelIsbn) {
        return library.toReturnBook(panelIsbn);
    }

    // Remover livros
    public void removeBook(StringBuilder isbn) {
        library.removeBook(isbn);
    }

    public void removeBook(String title) {
        library.removeBook(title);
    }
}
