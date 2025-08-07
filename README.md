<<<<<<< HEAD
# Library Manager

Un semplice programma Java per la gestione di una biblioteca personale. Permette di aggiungere, rimuovere, cercare e visualizzare libri in una collezione.

## Funzionalità

- Aggiungere un nuovo libro specificando titolo, autore, anno di pubblicazione, numero di pagine e genere.
- Rimuovere un libro tramite il titolo.
- Cercare libri per titolo, autore o genere (con ricerca case-insensitive e parziale per titolo e autore).
- Stampare tutti i libri presenti in ordine alfabetico per titolo.
- Controllo di input utente con gestione di input non validi e messaggi di errore.
- Evita l'inserimento di duplicati (libri già presenti).
- Limite massimo opzionale per l’anno di pubblicazione (default corrente + 2).

## Come usare

1. Compila ed esegui `App.java`.
2. Segui il menu interattivo per gestire la biblioteca.
3. Inserisci i dati richiesti; in caso di input errati, verrà richiesto nuovamente.

## Struttura del progetto

- `model/Book.java`: classe che rappresenta un libro.
- `model/Library.java`: gestione della collezione di libri con metodi di ricerca, aggiunta, rimozione e stampa.
- `utils/InputUtils.java`: utility per gestire l’input utente in modo sicuro.
- `App.java`: classe principale con il menu di interazione utente.

## Requisiti

- Java 8 o superiore.
- Libreria Lombok (per le annotazioni `@Getter`, `@Setter`, ecc.).

=======
# Library-Manager
>>>>>>> 0204e348c02c4692388913b383791f8aae7c317f
