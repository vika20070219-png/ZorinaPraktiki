package practice02.printing;

public record Book(String title) implements Printable {
    @Override
    public void print() {
        System.out.println("Книга: " + title);
    }

    public static void printBooks(Printable[] items) {
        for (Printable item : items) {
            if (item instanceof Book book) {
                System.out.println(book.title());
            }
        }
    }
}
