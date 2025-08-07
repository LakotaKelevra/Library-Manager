package model;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Library {
    private Set<Book> books = new HashSet<Book>();

    public void populate() {
    books.add(new Book("To Kill a Mockingbird", "Harper Lee", 1960, 336, "Classic Novel"));
    books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925, 180, "Classic Novel"));
    books.add(new Book("The Lord of the Rings", "J.R.R. Tolkien", 1954, 1178, "Fantasy"));
    books.add(new Book("Pride and Prejudice", "Jane Austen", 1813, 432, "Classic Novel"));
    books.add(new Book("Emma", "Jane Austen", 1815, 474, "Classic Novel"));
    books.add(new Book("Dracula", "Bram Stoker", 1897, 418, "Horror"));
    books.add(new Book("The Jewel of Seven Stars", "Bram Stoker", 1903, 320, "Horror"));
    books.add(new Book("The Call of the Wild", "Jack London", 1903, 128, "Adventure"));
    books.add(new Book("White Fang", "Jack London", 1906, 273, "Adventure"));
    books.add(new Book("The Count of Monte Cristo", "Alexandre Dumas", 1846, 1276, "Historical Fiction"));
    books.add(new Book("The Secret Garden", "Frances Hodgson Burnett", 1911, 331, "Children’s"));    
    }

    public boolean addBook(Book book) {
        if (this.books.contains(book)) {
            return false;
        } else {
            this.books.add(book);
        }
        return true;
    }

    public boolean removeBook(String title) {
        Optional<Book> bookToRemove = this.books.stream().filter(b -> b.getTitle().equalsIgnoreCase(title)).findFirst();

        if (!bookToRemove.isPresent()) {
            System.out.println("Libro non trovato");
            return false;
        } else {
            System.out.println("Rimuovo il libro: " + bookToRemove.get().getTitle());
            this.books.remove(bookToRemove.get());
            return true;
        }
    }

    public Set<Book> search(Predicate<Book> predicate) {
        Set<Book> result = new HashSet<>();
        for (Book book : this.books) {
            if (predicate.test(book)) {
                result.add(book);
            }
        }
        if (result.isEmpty()) {
            System.out.println("Nessun libro trovato"); 
        }
        return result;
    }

    public void printBookDetails(Book b) {
    System.out.println("Titolo: " + b.getTitle() + ", Autore: " + b.getAuthor() + ", Anno: " + b.getYear() + ", Pagine: " + b.getPages() + ", Genere: " + b.getGenre() + ".");
}
    public void printBooks() {
        Collection<Book> sortedBooks = this.books.stream().sorted(Comparator.comparing(book -> book.getTitle())).collect(Collectors.toList());
        sortedBooks.forEach(book -> this.printBookDetails(book));
        // this.books.forEach(book ->this.printBookDetails(book));
    }



}
