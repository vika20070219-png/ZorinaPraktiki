package practice02.store;

import java.util.ArrayList;
import java.util.List;

public class Shop {
    private final List<Computer> computers = new ArrayList<>();

    public boolean add(Computer computer) {
        if (computers.stream().anyMatch(existing -> existing.brand() == computer.brand()
                && existing.model().equalsIgnoreCase(computer.model()))) {
            return false;
        }
        return computers.add(computer);
    }

    public boolean remove(Brand brand, String model) {
        return computers.removeIf(computer -> computer.brand() == brand && computer.model().equalsIgnoreCase(model));
    }

    public List<Computer> find(Brand brand, int minimumMemory) {
        return computers.stream()
                .filter(computer -> computer.brand() == brand && computer.memory().gigabytes() >= minimumMemory)
                .toList();
    }

    public List<Computer> list() {
        return List.copyOf(computers);
    }
}
