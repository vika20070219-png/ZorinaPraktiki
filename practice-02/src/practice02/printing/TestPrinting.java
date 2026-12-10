package practice02.printing;

public class TestPrinting {
    public static void main(String[] args) {
        Printable[] publications = {
            new Book("Алгоритмы"), new Magazine("Наука и жизнь"), new Book("Java")
        };
        for (Printable publication : publications) {
            publication.print();
        }
        new Shop("Книжный уголок").print();

        System.out.println("Только журналы:");
        Magazine.printMagazines(publications);
        System.out.println("Только книги:");
        Book.printBooks(publications);
    }
}
