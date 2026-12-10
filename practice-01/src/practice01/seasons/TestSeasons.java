package practice01.seasons;

public class TestSeasons {
    public static void printPreference(Season season) {
        String preference = switch (season) {
            case WINTER -> "Я люблю зиму";
            case SPRING -> "Я люблю весну";
            case SUMMER -> "Я люблю лето";
            case AUTUMN -> "Я люблю осень";
        };
        System.out.println(preference);
    }

    public static void main(String[] args) {
        Season favorite = Season.SUMMER;
        System.out.printf("Любимое время года: %s (%d °C)%n",
                favorite.getLabel(), favorite.getAverageTemperature());
        printPreference(favorite);
        for (Season season : Season.values()) {
            System.out.printf("%s: %d °C, %s%n", season.getLabel(),
                    season.getAverageTemperature(), season.getDescription());
        }
    }
}
