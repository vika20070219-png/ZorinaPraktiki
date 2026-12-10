package practice05;

import java.util.Arrays;

public class Task04 {
    record Book(String title, int year) implements Comparable<Book> {
        @Override
        public int compareTo(Book other) {
            int byYear = Integer.compare(year, other.year);
            return byYear == 0 ? title.compareTo(other.title) : byYear;
        }
    }

    public static void main(String[] args) {
        Book[] books = {
            new Book("Алгоритмы", 2021), new Book("Структуры данных", 2018),
            new Book("Практикум", 2021), new Book("Основы Java", 2016)
        };
        Arrays.sort(books);
        for (Book book : books) {
            System.out.println(book.year() + " " + book.title());
        }
    }
}
