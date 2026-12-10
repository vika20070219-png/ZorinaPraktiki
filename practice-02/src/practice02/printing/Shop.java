package practice02.printing;

public record Shop(String name) implements Printable {
    @Override
    public void print() {
        System.out.println("Магазин: " + name);
    }
}
