package common;

import java.util.List;
import java.util.Map;

public class GameText {

    public static final List<String> UNKNOWN_MESSAGES = List.of(
            "Природа просит больше так не делать.",
            "Генетический материал отказался сотрудничать.",
            "Эксперимент успешно провален.",
            "Вы открыли новый вид. Прокуратура уже заинтересовалась.",
            "Научный руководитель покинул беседу.",
            "Полученный организм не предусмотрен ООП.",
            "Образец существует исключительно благодаря отсутствию контроля качества.",
            "Возможно, вам стоило поступить на другой факультет."
    );

    private static final Map<String, String> TRAIT_NAMES = Map.of(
            "FLUFFY", "Пушистый",
            "FLYING", "Летающий",
            "AROMATIC", "Ароматный",
            "AGGRESSIVE", "Агрессивный",
            "MAGICAL", "Магический",
            "AQUATIC", "Водоплавающий",
            "CALM", "Спокойный",
            "SMART", "Умный",
            "SMALL", "Маленький",
            "TECHNICAL", "Технологичный"
    );

    public static String getTraitName(String trait) {
        return TRAIT_NAMES.getOrDefault(trait, trait);
    }

    public static String getUnknownMessage(int id) {
        if (id >= 1 && id <= UNKNOWN_MESSAGES.size()) {
            return UNKNOWN_MESSAGES.get(id - 1);
        }

        return "";
    }

    public static String getIncubationMessage(int remainingTime) {
        int progress = (GameConfig.INCUBATION_TIME - remainingTime)
                * 100 / GameConfig.INCUBATION_TIME;

        if (progress < 25) {
            return "Образец подозревает, что его создали.";
        }

        if (progress < 50) {
            return "Формируется личность. Уже есть претензии.";
        }

        if (progress < 75) {
            return "Существо получило высшее образование раньше вас.";
        }

        if (progress < 100) {
            return "Образец готовится предъявить претензии к условиям содержания.";
        }

        return "Поздравляем. Теперь это ваша ответственность.";
    }

    public static String getEndingTitle(int successfulOrders, String reason) {
        if ("CHAOS_LIMIT".equals(reason)) {
            return "Государственный переворот";
        }

        if ("DISCONNECTED".equals(reason)) {
            return "Лаборатория закрыта";
        }

        switch (successfulOrders) {
            case 5:
                return "Нобелевские лауреатки";
            case 4:
                return "Гении отечественной генетики";
            case 3:
                return "Научная тройка";
            case 2:
                return "Экспериментальный позор";
            case 1:
                return "Академическая задолженность";
            case 0:
                return "Ошибка природы";
            default:
                return "";
        }
    }

    public static String getEndingDescription(int successfulOrders, String reason) {
        if ("CHAOS_LIMIT".equals(reason)) {
            return "Голубь Олег возглавил НИИ. Хомяк апокалипсиса назначен министром обороны.";
        }

        if ("DISCONNECTED".equals(reason)) {
            return "Второй сотрудник покинул лабораторию. Эксперимент прекращён.";
        }

        switch (successfulOrders) {
            case 5:
                return "Научное сообщество в ужасе, но результаты впечатляют.";
            case 4:
                return "Вашей лаборатории даже могут вернуть финансирование.";
            case 3:
                return "Не идеально, зато зачтено.";
            case 2:
                return "Результаты исследования засекречены из соображений репутации.";
            case 1:
                return "Ваши существа справились с жизнью лучше вас.";
            case 0:
                return "Комиссия так и не выяснила, были ли вы учёными.";
            default:
                return "";
        }
    }
}