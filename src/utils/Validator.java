package utils;

import model.Book;

import java.util.List;
import java.util.Map;

public class Validator {

    public static boolean isNumeric(String value) {
        return value != null && !value.isEmpty() && value.matches("\\d+");
    }

    public static String itemInMapIterator(Map<String, Book> isbn, String bookIsbn) {
        String mapKey = "";

        // Adiciona mais um a quantidade existente deste livro na isbn
        for (Map.Entry<String, Book> element : isbn.entrySet()) {

            if (element.getKey().equals(bookIsbn)) {
                mapKey = element.getKey();
            }
        }

        return mapKey;
    }

    public static int booksIterator(List<Book> books, String title) {
        int index = 0;

        for (Book book : books) {
            if (!book.getTitle().toLowerCase().equals(title.toLowerCase())) {
                index += 1;
            }
        }

        return index;
    }
}
