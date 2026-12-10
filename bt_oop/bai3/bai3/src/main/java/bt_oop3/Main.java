package bt_oop3;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Lap trinh Java");
        System.out.println(book.borrow());     // true
        System.out.println(book.borrow());     // false
        System.out.println(book.returnBook()); // true
        System.out.println(book.returnBook()); // false
        System.out.println(book.isBorrowed()); // false
    }
}