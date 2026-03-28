package ri.ilyxxxa.server.russianordsbynum;

import ri.ilyxxxa.server.russianordsbynum.interfaces.RussianWord;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class RussianWordsByNumUtils {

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
