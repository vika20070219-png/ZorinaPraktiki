package practice01.uml;

public class TestAuthor {
    public static void main(String[] args) {
        Author author = new Author("Анна Лебедева", "anna@example.org", 'F');
        System.out.println(author);
        author.setEmail("anna.books@example.org");
        System.out.println(author);
        System.out.printf("Имя: %s, пол: %c, почта: %s%n",
                author.getName(), author.getGender(), author.getEmail());
    }
}
