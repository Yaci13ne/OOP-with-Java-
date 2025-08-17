public class Exo1 { 
    public static void main(String[] args) { 
        // Création d'une instance de Library pour stocker des livres 
        Library<Book> bookLibrary = new Library<>(); 
         
        // Ajout de quelques livres 
        bookLibrary.addMedia(new Book("ISBN123", "Java Programming")); 
        bookLibrary.addMedia(new Book("ISBN456", "Data Structures and Algorithms")); 
         
        // Récupération du dernier livre ajouté 
        Book lastBook = bookLibrary.retrieveLast(); 
        System.out.println("Last Book: " + lastBook.getTitle()); 
         
        // Création d'une instance de Library pour stocker des films 
        Library<Movie> movieLibrary = new Library<>(); 
         
        // Ajout de quelques films 
        movieLibrary.addMedia(new Movie("The Shawshank Redemption")); 
        movieLibrary.addMedia(new Movie("Inception")); 
         
        // Récupération du dernier film ajouté 
        Movie lastMovie = movieLibrary.retrieveLast(); 
        System.out.println("Last Movie: " + lastMovie.getTitle()); 
    } 
}