package practice02.printing;

public record Magazine(String title) implements Printable {
    @Override
    public void print() {
        System.out.println("Журнал: " + title);
    }

    public static void printMagazines(Printable[] items) {
        for (Printable item : items) {
            if (item instanceof Magazine magazine) {
                System.out.println(magazine.title());
            }
        }
    }
}
