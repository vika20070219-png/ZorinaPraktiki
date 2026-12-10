package practice01.figures;

public class Square extends Rectangle {
    public Square() {
        this(1);
    }

    public Square(double side) {
        this(side, "blue", false);
    }

    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    public double getSide() {
        return getWidth();
    }

    public void setSide(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    @Override
    public void setWidth(double side) {
        setSide(side);
    }

    @Override
    public void setLength(double side) {
        setSide(side);
    }

    @Override
    public String toString() {
        return "Square[color=%s, filled=%s, side=%s]".formatted(color, filled, getSide());
    }
}
