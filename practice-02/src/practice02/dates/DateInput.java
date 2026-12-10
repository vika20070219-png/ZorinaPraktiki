package practice02.dates;

import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Locale;

final class DateInput {
    static final Locale RUSSIAN = Locale.forLanguageTag("ru-RU");
    static final DateTimeFormatter DATE = formatter("dd.MM.uuuu");
    static final DateTimeFormatter MINUTE = formatter("dd.MM.uuuu HH:mm");
    static final DateTimeFormatter SECOND = formatter("dd.MM.uuuu HH:mm:ss");

    private DateInput() {
    }

    static DateTimeFormatter formatter(String pattern) {
        return DateTimeFormatter.ofPattern(pattern, RUSSIAN).withResolverStyle(ResolverStyle.STRICT);
    }
}
