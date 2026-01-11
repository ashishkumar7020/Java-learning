package Challenges;
 // name of class ;
public class Challenge51 {
    // static instances variable;
    static int totalBooks;


    // non static instances variable
    String title;
    String author;
    String isbn;
     boolean isBorrowed;

     // static Code Block
     static{
         totalBooks=0;
     }
    {// Object Creation Init
        totalBooks++;
    }
        Challenge51(String isbn, String title, String author){
         this.author=author;
         this.isbn=isbn;
         this.title=title;
        }
        Challenge51(String isbn){
         this(isbn, "Unknown", "Unknown");
        }
    static int getTotalBooks() {
         return totalBooks;
    }

    void borrowBook(){
         if (isBorrowed){
             System.out.println("Book is already borrowed");
         }else{
             this.isBorrowed=true;
             System.out.println("Enjoy"+title);
         }
    }

    void returnBook(){
         if (isBorrowed){
             this.isBorrowed=false;
             System.out.println("Hope you enjoyed , Please leave your review");
         }else{
             System.out.println("this is already in the library");
         }
    }

     static void main() {
         Challenge51 designOfThings = new Challenge51("1","Unknown","Unknown");
         Challenge51 HorrorOfHearts = new Challenge51("2","lover","father");


         System.out.println(Challenge51.getTotalBooks());
         designOfThings.borrowBook();
         HorrorOfHearts.borrowBook();
         designOfThings.returnBook();
         designOfThings.returnBook();

     }

    }


