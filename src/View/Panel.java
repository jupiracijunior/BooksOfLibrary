package View;

import Controller.LibraryController;
import model.Book;
import utils.Conversor;

import java.util.Scanner;

public class Panel {
    private LibraryController controller = new LibraryController();
    private Scanner prompt = new Scanner(System.in);
    private String value;

    private void printOptions() {
        System.out.println("=============Select Options==============");
        System.out.println("1 - Cadastrar livro");
        System.out.println("2 - Listar livros");
        System.out.println("3 - Buscar livro");
        System.out.println("4 - Emprestar livro");
        System.out.println("5 - Devolver livro");
        System.out.println("6 - Remover livro");
        System.out.println("0 - Sair");
        System.out.println("=========================================");
        System.out.print("Enter selected number: ");
    }

    public Panel() {
        boolean loop = true;

        while (loop) {
            printOptions();
            value = prompt.nextLine();

            switch (Integer.parseInt(value)) {
                case 0:
                    System.out.println("=> Come back soon!");
                    loop = false;
                    break;
                case 1:
                    String ISBN;
                    String title;
                    String author;
                    String year;
                    Long qtd;

                    System.out.print("=> Write the ISBN: ");
                    ISBN = prompt.nextLine();

                    System.out.print("=> Write the title: ");
                    title = prompt.nextLine();

                    System.out.print("=> Write the author: ");
                    author = prompt.nextLine();

                    System.out.print("=> Write the year: ");
                    year = prompt.nextLine();

                    System.out.print("=> Write the quantity: ");
                    qtd = Long.parseLong(prompt.nextLine());

                    Book book = new Book();

                    book.setISBN(ISBN);
                    book.setTitle(title);
                    book.setAuthor(author);
                    book.setYear(year);
                    book.setQtd(qtd);

                    System.out.println(controller.newBook(book));
                    break;
                case 2:
                    System.out.println("=============Select Options==============");
                    System.out.println("1 - Listar todos os livros");
                    System.out.println("2 - Listar por titulo");
                    System.out.println("3 - Listar por autor");
                    System.out.println("4 - Listar por ano");
                    System.out.println("=========================================");
                    System.out.print("Enter selected number: ");
                    String listOption = prompt.nextLine();


                    switch (Integer.parseInt(listOption)) {
                        case 1:
                            System.out.println(controller.listAllBooks());
                            break;
                        case 2:
                            System.out.println(controller.listForTitle());
                            break;
                        case 3:
                            System.out.println(controller.listForAuthor());
                            break;
                        case 4:
                            System.out.println(controller.listForYear());
                            break;
                        default:
                            System.out.println("=> Insert a valid option!");
                            break;
                    }

                    break;
                case 3:
                    System.out.println("=============Select Options==============");
                    System.out.println("1 - Buscar por ISBN");
                    System.out.println("2 - Buscar por titulo");
                    System.out.println("=========================================");
                    System.out.print("Enter selected number: ");
                    String searchOption = prompt.nextLine();

                    switch (Integer.parseInt(searchOption)) {
                        case 1:
                            System.out.print("=> Insert ISBN value: ");
                            String searchIsbn = prompt.nextLine();

                            System.out.println(controller.searchForISBN(searchIsbn));
                            break;
                        case 2:
                            System.out.print("=> Insert title value: ");
                            String searchTitle = prompt.nextLine();

                            System.out.println(controller.searchForTitle(searchTitle));
                            break;
                        default:
                            System.out.println("=> Insert a valid option!");
                            break;
                    }
                    break;
                case 4:
                    System.out.println("=============Select Options==============");
                    System.out.println("1 - Emprestar por ISBN");
                    System.out.println("2 - Emprestar por titulo");
                    System.out.println("=========================================");
                    System.out.print("Enter selected number: ");
                    String lendOption = prompt.nextLine();

                    switch (Integer.parseInt(lendOption)) {
                        case 1:
                            System.out.print("=> Insert ISBN value: ");
                            String lendIsbn = prompt.nextLine();

                            System.out.println(controller.toLendForIsbn(lendIsbn));
                            break;
                        case 2:
                            System.out.print("=> Insert title value: ");
                            String lendTitle = prompt.nextLine();

                            System.out.println(controller.toLendForTitle(lendTitle));
                            break;
                        default:
                            System.out.println("=> Insert a valid option!");
                            break;
                    }
                    break;
                case 5:
                    System.out.print("Enter the book's ISBN: ");
                    String bookIsbn = prompt.nextLine();

                    System.out.println(controller.toReturnBook(bookIsbn));
                    break;
                case 6:
                    System.out.print("=> Write the name or index of the book: ");
                    String bookIndex = prompt.nextLine();

                    controller.removeBook(bookIndex);
                    break;
                default:
                    System.out.println("=> Select a valid option!");
                    break;
            }
        }


    }
}
