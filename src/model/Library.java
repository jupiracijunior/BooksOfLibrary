package model;

import javax.swing.text.html.HTMLDocument;
import java.util.*;

public class Library {
    List<Book> books = new ArrayList<>();
    Map<String, Book> isbn = new HashMap<>();
    Map<String, Long> storage = new HashMap<>();

    public String addBook(Book newBook) {
        for (Book bookIterator : books) {
            if (bookIterator.getTitle().equals(newBook.getTitle())) { // Verifica se ja existe pelo titulo
                bookIterator.setQtd(bookIterator.getQtd() + 1); // Adiciona mais um a quantidade existente deste livro no ArrayList

                // Adiciona mais um a quantidade existente deste livro na isbn
                for (Map.Entry<String, Book> element : isbn.entrySet()) {
                    String mapKey = element.getKey();

                    if (mapKey.equals(newBook.getISBN())) {
                        isbn.get(mapKey).setQtd(isbn.get(mapKey).getQtd() + 1);
                        storage.put(mapKey, storage.get(mapKey) + 1); // Adiciona mais um a quantidade existente deste livro no storage
                    }
                }

                // Retorna uma mensagem para o usuario
                return "=> This title already exists. A new book add at the storage.";
            }

            if (bookIterator.getISBN().equals(newBook.getISBN())) { // Verifica se ja existe pela ISBN
                bookIterator.setQtd(bookIterator.getQtd() + 1); // Adiciona mais um a quantidade existente deste livro no ArrayList

                // Adiciona mais um a quantidade existente deste livro no Map
                for (Map.Entry<String, Book> element : isbn.entrySet()) {
                    String mapKey = element.getKey();

                    if (mapKey.equals(newBook.getISBN())) {
                        isbn.get(mapKey).setQtd(isbn.get(mapKey).getQtd() + 1);
                        storage.put(mapKey, storage.get(mapKey) + 1); // Adiciona mais um a quantidade existente deste livro no storage
                    }
                }

                // Retorna uma mensagem para o usuario
                return "=> This ISBN already exists. A new book add at the storage.";
            }
        }

        books.add(newBook);
        isbn.put(newBook.getISBN(), newBook);
        storage.put(newBook.getISBN(), newBook.getQtd());
        return "";
    }

    public void removeBook(StringBuilder panelIsbn) {
        String mapKey = "";
        int index = 0;

        for (Map.Entry<String, Book> element : isbn.entrySet()) {
            mapKey = element.getKey();

            // verifica se a chave e igual a ISBN passada pelo usuario e se e possível decrementar da quantidade
            if (mapKey.equals(panelIsbn.toString()) && isbn.get(mapKey).getQtd() != 0) {
                isbn.get(mapKey).setQtd(isbn.get(mapKey).getQtd() - 1);

                // Itera sobre o arrayList se encotra o ISBN correspondente decrementa em um
                for (Book book : books) {
                    if (!book.getISBN().equals(mapKey)) {
                        index += 1;
                    } else {
                        books.get(index).setQtd(books.get(index).getQtd() - 1);
                    }
                }

                return;
            }
        }

        isbn.remove(mapKey);
        books.remove(index);
    }

    public void removeBook(String title) {
        int index = 0;

        for (Book book : books) {
            if (!book.getTitle().equals(title)) {
                index += 1;
            } else {
                if (book.getQtd() == 0) {
                    isbn.remove(books.get(index).getISBN());
                    storage.remove(books.get(index).getISBN());
                    books.remove(index);
                    return;
                }
            }
        }

        storage.put(books.get(index).getISBN(), books.get(index).getQtd() - 1); // Decrementa um na quantidade de livros no storage
        isbn.get(books.get(index).getISBN()).setQtd(isbn.get(books.get(index).getISBN()).getQtd() - 1); // Decrementa um na quantidade de livros na isbn
        books.get(index).setQtd(books.get(index).getQtd() - 1); // decrementa um na quantidade de livros no ArrayList
    }

    public String listAllBooks() {
        StringBuilder prompt = new StringBuilder();

        Iterator<Book> book = books.iterator();

        while (book.hasNext()) {
            prompt.append(book.next().getTitle() + "\n");
        }

        return prompt.toString();
    }

    public String listForTitle() {
        books.sort(Comparator.comparing(b -> b.getTitle()));

        StringBuilder prompt = new StringBuilder();

        Iterator<Book> book = books.iterator();

        while (book.hasNext()) {
            prompt.append(book.next().getTitle() + "\n");
        }

        return prompt.toString();
    }

    public String listForAuthor() {
        books.sort(Comparator.comparing(b -> b.getAuthor()));

        StringBuilder prompt = new StringBuilder();

        Iterator<Book> book = books.iterator();

        while (book.hasNext()) {
            Book iterator = book.next();
            prompt.append(iterator.getTitle() + " - " + iterator.getAuthor() + "\n");
        }

        return prompt.toString();
    }

    public String listForYear() {
        books.sort((b1, b2) -> Integer.compare(Integer.parseInt(b1.getYear()), Integer.parseInt(b2.getYear())));

        StringBuilder prompt = new StringBuilder();

        Iterator<Book> book = books.iterator();

        while (book.hasNext()) {
            Book iterator = book.next();
            prompt.append(iterator.getTitle() + " - " + iterator.getYear() + "\n");
        }

        return prompt.toString();
    }

    public String searchForISBN(String panelIsbn) {
        return isbn.get(panelIsbn).toString();
    }

    public String searchForTitle(String title) {
        int index = 0;

        for (Book book : books) {
            if (book.getTitle().toLowerCase().equals(title.toLowerCase())) {
                return book.toString();
            }
        }

        return "This book not exist.";
    }

    public String toLendForIsbn(String panelIsbn) {
        if (storage.get(panelIsbn) > 0) {
            storage.put(panelIsbn, storage.get(panelIsbn) - 1);
            return "=> Book lended.";
        } else {
            return "=> Out of stock";
        }
    }

    public String toLendForTitle(String title) {
        int index = 0;

        for (Book book : this.books) {
            if (!book.getTitle().toLowerCase().equals(title.toLowerCase())) {
                index += 1;
            }
        }

        String bookIsbn = this.books.get(index).getISBN();

        if (storage.get(bookIsbn) > 0) {
            storage.put(bookIsbn, storage.get(bookIsbn) - 1);
            return "=> Book lended.";
        } else {
            return "=> Out of stock";
        }
    }

    public String toReturnBook(String panelIsbn) {
        int difStock = this.isbn.get(panelIsbn).getQtd().intValue() - storage.get(panelIsbn).intValue();

        if (difStock > 0) {
            storage.put(panelIsbn, storage.get(panelIsbn) + 1); // Devolve um livro ao estoque
            return "Book returned.";
        } else {
            return "Full stock. Add more books.";
        }
    }

}