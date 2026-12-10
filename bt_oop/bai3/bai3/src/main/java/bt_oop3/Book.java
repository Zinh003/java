package bt_oop3;

public class Book {
    private String title;
    private boolean borrowed = false;

    public Book(String title) {
        this.title = title;
    }

    public boolean borrow() {
        if (borrowed) {
            return false;
        }
        borrowed = true;
        return true;
    }

    public boolean returnBook() {
        if (!borrowed) {
            return false;
        }
        borrowed = false;
        return true;
    }

    public boolean isBorrowed() {
        return borrowed;
    }
}