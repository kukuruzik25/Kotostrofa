package common;

import java.util.List;
import java.util.Map;

public class GameConfig {
    public static final int TOTAL_ORDERS = 5;
    public static final int INCUBATION_TIME = 15;
    public static final int ANOMALY_TIME = 6;
    public static final int MAX_CHAOS = 100;
    public static final int MAX_ANOMALIES = 2;

    public static final Map<String, String> DNA_NAMES = Map.ofEntries(
            Map.entry("CAT", "Кот"),
            Map.entry("OWL", "Сова"),
            Map.entry("CROISSANT", "Круассан"),
            Map.entry("HAMSTER", "Хомяк"),
            Map.entry("DEMON", "Демон"),
            Map.entry("FROG", "Жаба"),
            Map.entry("BUTTERFLY", "Бабочка"),
            Map.entry("MUSHROOM", "Гриб"),
            Map.entry("CARP", "Карась"),
            Map.entry("CAPYBARA", "Капибара"),
            Map.entry("MANDARIN", "Мандарин"),
            Map.entry("PIGEON", "Голубь"),
            Map.entry("CROWN", "Корона"),
            Map.entry("CHEESE", "Сыр"),
            Map.entry("CUCUMBER", "Огурец"),
            Map.entry("PRINTER", "Принтер")
    );

    public static final List<Creature> CREATURES = List.of(
            new Creature(
                    "CATOOWL", "Котосыч",
                    "CAT", "OWL", 35, 39, 50, 70,
                    "Осуждает окружающих даже во сне.",
                    "FLUFFY", "FLYING"
            ),
            new Creature(
                    "CROISSANTCAT", "Круассанкот",
                    "CAT", "CROISSANT", 30, 34, 30, 50,
                    "Оставляет шерсть и крошки.",
                    "FLUFFY", "AROMATIC"
            ),
            new Creature(
                    "HAMSTERDEMON", "Хомяк апокалипсиса",
                    "HAMSTER", "DEMON", 40, 44, 40, 60,
                    "Требует семечки и мировое господство.",
                    "FLUFFY", "AGGRESSIVE"
            ),
            new Creature(
                    "FROGFLY", "Жабочка",
                    "FROG", "BUTTERFLY", 25, 29, 70, 90,
                    "Летает исключительно из чувства превосходства.",
                    "FLYING", "MAGICAL"
            ),
            new Creature(
                    "MYCELIUM", "Мяуцелиум",
                    "CAT", "MUSHROOM", 25, 29, 70, 90,
                    "Размножается спорами и пассивной агрессией.",
                    "FLUFFY", "MAGICAL"
            ),
            new Creature(
                    "CARPCAT", "Карась Васильевич",
                    "CAT", "CARP", 25, 30, 80, 100,
                    "Ненавидит воду. Живёт в воде.",
                    "FLUFFY", "AQUATIC"
            ),
            new Creature(
                    "CAPYORANGE", "Капибарин",
                    "CAPYBARA", "MANDARIN", 30, 35, 50, 70,
                    "Единственный психически здоровый сотрудник НИИ.",
                    "CALM", "AROMATIC"
            ),
            new Creature(
                    "OLEG", "Голубь Олег",
                    "PIGEON", "CROWN", 33, 38, 45, 65,
                    "Знает слишком много.",
                    "FLYING", "SMART"
            ),
            new Creature(
                    "CATOLICISM", "Котолицизм",
                    "CAT", "DEMON", 36, 40, 40, 60,
                    "Смотрит в пустой угол комнаты и иногда получает оттуда ответ.",
                    "FLUFFY", "MAGICAL", "AGGRESSIVE"
            ),
            new Creature(
                    "HAMFLY", "Хомылёк",
                    "HAMSTER", "BUTTERFLY", 28, 32, 45, 65,
                    "Летает, но только после того, как достаточно разгонится.",
                    "SMALL", "FLYING"
            ),
            new Creature(
                    "FROGKING", "Его Жабейшество",
                    "FROG", "CROWN", 25, 30, 70, 90,
                    "Не работает с 2007 года, но получает зарплату директора.",
                    "SMART", "AGGRESSIVE"
            ),
            new Creature(
                    "SATANPIGEON", "Голубь Сатанаил",
                    "PIGEON", "DEMON", 38, 42, 40, 60,
                    "Считает памятники своей частной собственностью.",
                    "FLYING", "AGGRESSIVE"
            ),
            new Creature(
                    "CAPYBARON", "Капибарон",
                    "CAPYBARA", "CROWN", 30, 35, 65, 85,
                    "Решает политические конфликты коллективным купанием.",
                    "CALM", "SMART"
            ),
            new Creature(
                    "MUSHOWL", "Грибосыч",
                    "OWL", "MUSHROOM", 25, 30, 75, 90,
                    "Получил кандидатскую степень, не покидая пень.",
                    "SMART", "MAGICAL"
            ),
            new Creature(
                    "HAMORANGE", "Хомандарин",
                    "HAMSTER", "MANDARIN", 30, 34, 45, 65,
                    "Чистится от кожуры, но очень обижается.",
                    "SMALL", "AROMATIC"
            ),
            new Creature(
                    "FROISSANT", "Жабассан",
                    "FROG", "CROISSANT", 26, 30, 75, 95,
                    "Французский завтрак, который не согласен со своей судьбой.",
                    "AROMATIC", "AQUATIC"
            ),
            new Creature(
                    "CARPFLY", "Карасёлок",
                    "CARP", "BUTTERFLY", 24, 29, 80, 100,
                    "Ни рыба, ни птица, ни адекватный результат эксперимента.",
                    "FLYING", "AQUATIC"
            ),
            new Creature(
                    "CAPYMUSH", "Капибарий",
                    "CAPYBARA", "MUSHROOM", 26, 31, 70, 90,
                    "В неподвижном состоянии становится частью лесного ландшафта.",
                    "CALM", "MAGICAL"
            ),
            new Creature(
                    "OWLORANGE", "Сова Новогодняя",
                    "OWL", "MANDARIN", 29, 34, 45, 65,
                    "Поздравляет исключительно с понедельником.",
                    "SMART", "AROMATIC"
            ),
            new Creature(
                    "CHEESECAT", "Сырок Муркович",
                    "CAT", "CHEESE", 28, 32, 40, 60,
                    "При падении со стола получает дополнительные дырки.",
                    "FLUFFY", "SMALL"
            ),
            new Creature(
                    "CUCUMDEMON", "Огуремон",
                    "CUCUMBER", "DEMON", 32, 36, 65, 85,
                    "Вызывает страх у кошек и работников овощного отдела.",
                    "SMALL", "AGGRESSIVE"
            ),
            new Creature(
                    "HAMPUTER", "Хомпьютер",
                    "HAMSTER", "PRINTER", 31, 36, 30, 50,
                    "Работает на семечках и отказывается печатать перед дедлайном.",
                    "SMALL", "TECHNICAL"
            ),
            new Creature(
                    "OWLSERVER", "Совервер",
                    "OWL", "PRINTER", 30, 35, 30, 50,
                    "Не спит ночами, потому что обслуживает сервер.",
                    "SMART", "TECHNICAL"
            ),
            new Creature(
                    "CUCUMCAPY", "Огурибара",
                    "CAPYBARA", "CUCUMBER", 25, 30, 80, 95,
                    "Достигла абсолютного дзена после трёх дней в рассоле.",
                    "CALM", "AQUATIC"
            )
    );

    public static final Creature UNKNOWN = new Creature(
            "UNKNOWN", "Ошибка природы №404",
            "-", "-", 35, 39, 50, 70,
            "Природа просит больше так не делать."
    );

    public static boolean isValidDna(String dna) {
        return DNA_NAMES.containsKey(dna);
    }

    public static Creature findCreature(String dna1, String dna2) {
        for (Creature creature : CREATURES) {
            if (creature.matchesDna(dna1, dna2)) {
                return creature;
            }
        }

        return UNKNOWN;
    }

    public static Creature getCreatureById(String id) {
        if (UNKNOWN.getId().equals(id)) {
            return UNKNOWN;
        }

        for (Creature creature : CREATURES) {
            if (creature.getId().equals(id)) {
                return creature;
            }
        }

        return null;
    }
}