package ri.ilyxxxa.server.russianordsbynum;

import ri.ilyxxxa.server.russianordsbynum.interfaces.RussianWord;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.Map;

public class RussianWordsByNumUtils {

    private static final String DATE_TIME_FORMAT = "%d %s %d в %02d:%02d (МСК)";

    private static final Map<Integer, String> MONTHES_NAMES_MAP = Map.ofEntries(
            Map.entry(1, "января"),
            Map.entry(2, "февраля"),
            Map.entry(3, "марта"),
            Map.entry(4, "апреля"),
            Map.entry(5, "мая"),
            Map.entry(6, "июня"),
            Map.entry(7, "июля"),
            Map.entry(8, "августа"),
            Map.entry(9, "сентября"),
            Map.entry(10, "октября"),
            Map.entry(11, "ноября"),
            Map.entry(12, "декабря")
    );

    public RussianWordsByNumUtils() {
        throw new UnsupportedOperationException("RussianWordsByNumUtils is utility class");
    }

    public static String getWordWithNum(RussianWord word, int num) {
        var strBuilder = new StringBuilder(num + " ");
        return processWord(strBuilder, word, num);
    }

    public static String getWordWithNumDecimal(RussianWord word, BigDecimal num) {
        var strBuilder = new StringBuilder(num.setScale(2, RoundingMode.HALF_UP) + " ");
        var intNum = num.intValue();
        return processWord(strBuilder, word, intNum);
    }

    public static String getDateTimeRussianStr(OffsetDateTime dateTime) {
        var day = dateTime.getDayOfMonth();
        var month = MONTHES_NAMES_MAP.getOrDefault(dateTime.getMonthValue(), "неизвестного месяца");
        var year = dateTime.getYear();

        var hours = dateTime.getHour();
        var minutes = dateTime.getMinute();

        return String.format(DATE_TIME_FORMAT, day, month, year, hours, minutes);
    }

    private static String processWord(StringBuilder builder, RussianWord word, int num) {
        if (num < 0) {
            num = num * -1;
        }

        int lastDigit = num % 10;
        int lastTwoDigits = num % 100;

        if (lastTwoDigits >= 11 && lastTwoDigits <= 14) {
            builder.append(word.getAnotherWord());
            return builder.toString();
        }

        switch (lastDigit) {
            case 1 -> builder.append(word.getOneWord());
            case 2, 3, 4 -> builder.append(word.getTwoToFourWord());
            default -> builder.append(word.getAnotherWord());
        }
        return builder.toString();
    }
}
