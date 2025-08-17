
public class Book implements Media { 
    
private String isbn; 
   private String title; 
    
   public Book(String isbn, String title) { 
       this.isbn = isbn; 
       this.title = title; 
   } 
    
   public String getTitle() { 
       return title; 
   } 
} 