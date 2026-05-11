package LuyenTap2;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Java","James",100);
        Book b2 = new Book("Python", "Guido", 120);
        Book b3 = new Book("C++","Bjarne",150);
        Book[] books = {b1,b2,b3};

        for (int i = 0; i < books.length; i++) {
            books[i].printInfo();
        }
    }
}
