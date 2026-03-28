package ri.ilyxxxa.server.russianordsbynum.impls;

import ri.ilyxxxa.server.russianordsbynum.interfaces.RussianWord;

public class BasicExampleOfRealization implements RussianWord {
    @Override
    public String getOneWord() {
        return "пример";
    }

    @Override
    public String getTwoToFourWord() {
        return "примера";
    }

    @Override
    public String getAnotherWord() {
        return "примеров";
    }
}
