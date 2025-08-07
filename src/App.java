import java.time.LocalDate;
import java.util.Scanner;

import model.Book;
import model.Library;
import utils.InputUtils;

public class App {
    public static void main(String[] args) throws Exception {
        Library library = new Library();
        library.populate();
        Scanner scanner = new Scanner(System.in);
        Boolean exit = false;

        while (!exit) {
            System.out.println("1. Aggiungi libro");
            System.out.println("2. Rimuovi libro");
            System.out.println("3. Cerca per titolo");
            System.out.println("4. Cerca per autore");
            System.out.println("5. Cerca per genere");
            System.out.println("6. Stampa tutti i libri");
            System.out.println("7. Esci");
            System.out.println();

            while (!scanner.hasNextInt()) {
                System.out.println("Seleziona un'opzione");
                scanner.nextLine(); // pulisce la linea errata

            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("1. Aggiungi libro");
                    String title = InputUtils.askNonEmptyString(scanner, "Inserisci il titolo del libro");
                    String author = InputUtils.askNonEmptyString(scanner, "Inserisci l'autore del libro");
                    String genre = InputUtils.askNonEmptyString(scanner, "Inserisci il genere del libro");
                    int year = InputUtils.askPositiveInteger(scanner, "Inserisci l'anno di pubblicazione del libro", (LocalDate.now().getYear() + 2));
                    int pages = InputUtils.askPositiveInteger(scanner, "Inserisci il numero di pagine del libro");             
                    Book book = new Book(title, author, year, pages, genre);
                    boolean result = library.addBook(book);
                    if (result) {
                        System.out.println("Libro aggiunto con successo.");
                        System.out.println();
                    } else {
                        System.out.println("Libro già presente");
                        System.out.println();
                    }
                    break;

                case 2:
                    System.out.println("2. Rimuovi libro");
                    String titleToRemove = InputUtils.askNonEmptyString(scanner, "Inserisci il titolo del libro da rimuovere");
                    boolean removed = library.removeBook(titleToRemove);
                    if (removed) {
                        System.out.println("Libro rimosso con successo.");
                        System.out.println();
                    } else {
                        System.out.println("Libro non trovato.");
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("3. Cerca per titolo");
                    String titleToSearch = InputUtils.askNonEmptyString(scanner, "Inserisci il titolo del libro da cercare");
                    library.search(b -> b.getTitle().toLowerCase().contains(titleToSearch.toLowerCase()))
                            .forEach(b -> library.printBookDetails(b));
                    System.out.println();
                    break;

                case 4:
                    System.out.println("4. Cerca per autore");
                    String authorToSearch = InputUtils.askNonEmptyString(scanner, "Inserisci l'autore del libro da cercare");
                    library.search(b -> b.getAuthor().toLowerCase().contains(authorToSearch.toLowerCase()))
                            .forEach(b -> library.printBookDetails(b));
                    System.out.println();
                    break;

                case 5:
                    System.out.println("5. Cerca per genere");
                    String genreToSearch = InputUtils.askNonEmptyString(scanner, "Inserisci il genere del libro da cercare");
                    library.search(b -> b.getGenre().equalsIgnoreCase(genreToSearch))
                            .forEach(b -> library.printBookDetails(b));
                    System.out.println();

                    break;

                case 6:
                    System.out.println("6. Stampa tutti i libri");
                    library.printBooks();
                    System.out.println();
                    break;

                case 7:
                    exit = true;
                    scanner.close();
                    break;

                default:
                    System.out.println("Scelta non valida");
                    System.out.println();
                    break;
            }

        }

    }
}
