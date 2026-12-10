package practice01.seasons;

public enum Season {
    WINTER("Зима", -10),
    SPRING("Весна", 10),
    SUMMER("Лето", 25) {
        @Override
        public String getDescription() {
            return "Тёплое время года";
        }
    },
    AUTUMN("Осень", 8);

    private final String label;
    private final int averageTemperature;

    Season(String label, int averageTemperature) {
        this.label = label;
        this.averageTemperature = averageTemperature;
    }

    public String getLabel() {
        return label;
    }

    public int getAverageTemperature() {
        return averageTemperature;
    }

    public String getDescription() {
        return "Холодное время года";
    }
}
