import java.util.ArrayList;
import java.util.Collections;
public class Practice_oops_books_library {
    static class Book {
        private String Title;
        private String Author;
        private String ISBN;

        public Book(String Title, String Author, String ISBN) {
            this.Title = Title;
            this.Author = Author;
            this.ISBN = ISBN;
        }

        public String getTitle() {
            return Title;
        }

        public void setTitle(String Title) {
            this.Title = Title;
        }

        public String getAuthor() {
            return Author;
        }

        public void setAuthor(String Author) {
            this.Author = Author;
        }

        public String getISBN() {
            return ISBN;
        }

        public void setISBN(String ISBN) {
            this.ISBN = ISBN;
        }

        public void displayBookInfo() {
            System.out.println("Title : " + Title);
            System.out.println("Author : " + Author);
            System.out.println("ISBN : " + ISBN);
            System.out.println("--------------");
        }
    }
    public static void main(String [] args){
        ArrayList<Book> library = new ArrayList<>();
        Book b1 = new Book("Java Basics","John Smith","12345");
        Book b2 = new Book("Oops in Java","Jane Doe","67890");
        library.add(b1);
        library.add(b2);

        System.out.println("Library Books");
        for(Book b : library){
            b.displayBookInfo();
        }
    }
}



