package practice03.objects;

import java.time.Instant;
import java.util.Date;
import java.util.Locale;

public class StaticAnalysis {
    static final class F {
        int i = 7;
        static String s = "общее поле";

        void imethod() {
            System.out.println("Метод экземпляра");
        }

        static void smethod() {
            System.out.println("Статический метод");
        }
    }

    static final class Test {
        private final int count;

        Test(int count) {
            this.count = count;
        }

        public int getCount() {
            return count;
        }

        public static int factorial(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Факториал определён для неотрицательных чисел.");
            }
            int result = 1;
            for (int i = 2; i <= n; i++) {
                result = Math.multiplyExact(result, i);
            }
            return result;
        }

        public static void main(String[] args) {
            Test sample = new Test(4);
            System.out.println("getCount(): " + sample.getCount());
            System.out.println("factorial(6): " + factorial(6));
        }
    }

    static final class C {
        private final Circle circle = new Circle(2);

        public static void main(String[] args) {
            new C().method1();
        }

        public void method1() {
            method2();
        }

        public void method2() {
            System.out.printf(Locale.ROOT, "Площадь круга: %.4f%n", circle.getArea());
        }
    }

    @SuppressWarnings("static")
    private static void demonstrateF() {
        F f = new F();
        System.out.println("1. " + f.i);
        System.out.println("2. " + f.s);
        System.out.print("3. ");
        f.imethod();
        System.out.print("4. ");
        f.smethod();
        System.out.println("5. F.i: требуется экземпляр");
        System.out.println("6. " + F.s);
        System.out.println("7. F.imethod(): требуется экземпляр");
        System.out.print("8. ");
        F.smethod();
    }

    public static void main(String[] args) {
        demonstrateF();
        Test.main(args);
        C.main(args);
        Date[] dates = new Date[10];
        System.out.println("dates[0] до заполнения: " + dates[0]);
        dates[0] = Date.from(Instant.parse("2026-12-01T10:30:00Z"));
        System.out.println("dates[0] после заполнения (UTC): " + dates[0].toInstant());
    }
}
