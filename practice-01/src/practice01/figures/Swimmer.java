package practice01.figures;

public class Swimmer extends Swim {
    @Override
    public void swim() {
        System.out.println("Плыву.");
    }

    public static void main(String[] args) {
        Swim swimmer = new Swimmer();
        swimmer.run();
        swimmer.swim();
    }
}
