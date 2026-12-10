package practice06;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CollectionsDemo {
    public static void main(String[] args) {
        System.out.println("ArrayList");
        ArrayList<String> cities = new ArrayList<>(List.of("Тула", "Омск", "Пермь"));
        cities.add(1, "Уфа");
        System.out.println("Элемент [1]: " + cities.get(1));
        cities.set(1, "Псков");
        System.out.println("Есть Пермь: " + cities.contains("Пермь"));
        cities.remove("Омск");
        System.out.println(cities + ", размер " + cities.size());

        System.out.println("\nLinkedList");
        LinkedList<String> queue = new LinkedList<>(List.of("Вторая", "Третья"));
        queue.addFirst("Первая");
        queue.addLast("Четвёртая");
        System.out.println(queue);
        System.out.println("Из начала: " + queue.removeFirst());
        System.out.println("С конца: " + queue.removeLast());
        System.out.println(queue);

        System.out.println("\nMyArrayList");
        MyArrayList<Integer> numbers = new MyArrayList<>();
        numbers.addAll(List.of(19, 3, 12, 8, 24, 7));
        numbers.add(1, 5);
        System.out.println("Заменено: " + numbers.set(3, 14));
        System.out.println("Удалено: " + numbers.remove(0));
        numbers.sort(Integer::compareTo);
        System.out.println(numbers + ", размер " + numbers.size());
    }
}
