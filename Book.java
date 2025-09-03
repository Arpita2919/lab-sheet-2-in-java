public class Book {
   
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        if (price <= 0) {
            System.out.println("Price must be greater than 0");
        }
        this.title = title;
        this.author = author;
        this.price = price;
    }

    
    public void displayDetails() {
        System.out.println("Title: " + title + ", Author: " + author + ", Price: " + price);
    }

   
    public static void main(String[] args) {
        Book b1 = new Book("Java Programming", "James Gosling", 599.0);
        b1.displayDetails();
    }
}