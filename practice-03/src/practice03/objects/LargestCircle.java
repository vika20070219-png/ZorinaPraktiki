package practice03.objects;

import java.util.Locale;

public class LargestCircle {
    public static void main(String[] args) {
        double[] radii = {1, 2.5, 3, 5.5, 4, 1.5, 2, 4.5, 3.5, 5};
        if (args.length != 0) {
            radii = java.util.Arrays.stream(args).mapToDouble(Double::parseDouble).toArray();
        }
        Circle[] circles = new Circle[radii.length];
        int largest = 0;
        for (int i = 0; i < circles.length; i++) {
            circles[i] = new Circle(radii[i]);
            if (circles[i].getArea() > circles[largest].getArea()) {
                largest = i;
            }
        }
        Circle result = circles[largest];
        System.out.printf(Locale.ROOT, "Круг № %d, радиус %.2f, площадь %.2f%n",
                largest + 1, result.radius(), result.getArea());
    }
}
