package practice02.contracts;

import java.math.BigDecimal;

public class TestContracts {
    private record Planet(String getName) implements Nameable {}
    private record Animal(String getName) implements Nameable {}
    private record Ticket(BigDecimal getPrice) implements Priceable {}
    private record Course(BigDecimal getPrice) implements Priceable {}

    public static void main(String[] args) {
        Nameable[] named = {new Planet("Марс"), new Animal("Рысь")};
        for (Nameable item : named) {
            System.out.println("Имя: " + item.getName());
        }
        Priceable[] priced = {new Ticket(new BigDecimal("450.00")), new Course(new BigDecimal("2900.00"))};
        for (Priceable item : priced) {
            System.out.println("Цена: " + item.getPrice() + " руб.");
        }
    }
}
