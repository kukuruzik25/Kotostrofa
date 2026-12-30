package common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class GameConfig {
    public static final int TOTAL_ORDERS = 5;
    public static final int INCUBATION_TIME = 25;
    public static final int ANOMALY_TIME = 10;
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

    public static final List<Order> ORDERS = List.of(
            new Order("O1", "CATOOWL", "Ведьма Гертруда",
                    "Мне нужен пушистый летающий питомец. Предыдущий улетел с моим мужем.", "FLUFFY", "FLYING"),
            new Order("O2", "CROISSANTCAT", "Пекарь",
                    "Нужен пушистый талисман, который пахнет выпечкой.", "FLUFFY", "AROMATIC"),
            new Order("O3", "HAMSTERDEMON", "Таинственный мужчина",
                    "Мне нужен пушистый, но крайне агрессивный хомяк.", "FLUFFY", "AGGRESSIVE"),
            new Order("O4", "FROGFLY", "Ведьма-стажёр",
                    "Питомец должен летать и обладать магией.", "FLYING", "MAGICAL"),
            new Order("O5", "MYCELIUM", "Лесная ведьма",
                    "Хочу пушистого и магического друга.", "FLUFFY", "MAGICAL"),
            new Order("O6", "CARPCAT", "Аквариумист",
                    "Нужен питомец, который плавает, но выглядит как котик.", "FLUFFY", "AQUATIC"),
            new Order("O7", "CAPYORANGE", "Уставший студент",
                    "Хочу кого-нибудь спокойного, чтобы ещё пахло мандаринами.", "CALM", "AROMATIC"),
            new Order("O8", "OLEG", "Директор НИИ",
                    "Ищу умное летающее существо на должность заместителя.", "FLYING", "SMART"),
            new Order("O9", "CATOOWL", "Студентка общежития",
                    "Хочу кого-нибудь пушистого, кто сможет залетать через окно после закрытия общаги.", "FLUFFY", "FLYING"),
            new Order("O10", "CATOOWL", "Одинокая женщина",
                    "Нужен кот, который способен улететь от бытовых проблем. Желательно вместе со мной.", "FLUFFY", "FLYING"),
            new Order("O11", "CROISSANTCAT", "Французский турист",
                    "Хочу питомца, который каждое утро будет напоминать мне о Париже, а не о стоимости аренды.", "FLUFFY", "AROMATIC"),
            new Order("O12", "CROISSANTCAT", "Владелица кофейни",
                    "Мне нужен кто-то милый для привлечения клиентов. Бариста увольняются, а кот хотя бы не требует отпуск.", "FLUFFY", "AROMATIC"),
            new Order("O13", "HAMSTERDEMON", "Бизнес-тренер",
                    "Хочу питомца с характером лидера. Чтобы был готов уничтожить конкурентов и выйти на новый уровень дохода.", "FLUFFY", "AGGRESSIVE"),
            new Order("O14", "HAMSTERDEMON", "Соседка сверху",
                    "Нужно пушистое животное, которое будет ненавидеть людей вместо меня.", "FLUFFY", "AGGRESSIVE"),
            new Order("O15", "FROGFLY", "Фея на пенсии",
                    "Хочу летающую помощницу. Сама я уже не летаю, спина.", "FLYING", "MAGICAL"),
            new Order("O16", "FROGFLY", "Организатор детских праздников",
                    "Нужно магическое летающее существо. Главное, чтобы дети не потребовали вернуть деньги.", "FLYING", "MAGICAL"),
            new Order("O17", "MYCELIUM", "Грибник Геннадий",
                    "Нужен магический кот, который разделяет мою любовь к лесу. Жена сказала, что это уже клиника.", "FLUFFY", "MAGICAL"),
            new Order("O18", "MYCELIUM", "Любительница комнатных растений",
                    "Хочу что-нибудь пушистое и волшебное. Все обычные растения у меня умерли.", "FLUFFY", "MAGICAL"),
            new Order("O19", "CARPCAT", "Рыбак Валера",
                    "Хочу пушистую рыбу. Чтобы жена хотя бы раз обрадовалась моему улову.", "FLUFFY", "AQUATIC"),
            new Order("O20", "CARPCAT", "Ребёнок",
                    "Мама сказала, что кота нельзя, а рыбку можно. Сделайте так, чтобы юридически это была рыбка.", "FLUFFY", "AQUATIC"),
            new Order("O21", "CAPYORANGE", "Психотерапевт",
                    "Нужен ароматный питомец с устойчивой психикой. Хотя бы у кого-то в кабинете она должна быть.", "CALM", "AROMATIC"),
            new Order("O22", "CAPYORANGE", "Новогодний корпоратив",
                    "Нужно спокойное существо с запахом праздника. Коллектив сам по себе достаточно нестабилен.", "CALM", "AROMATIC"),
            new Order("O23", "OLEG", "Студент ИТИС",
                    "Нужен интеллектуальный летающий питомец, способный доставить семестровку преподавателю до дедлайна.", "FLYING", "SMART"),
            new Order("O24", "OLEG", "Предприниматель",
                    "Хочу умного голубя для деловых переговоров. Опыт территориальных конфликтов приветствуется.", "FLYING", "SMART"),
            new Order("O25", "CATOLICISM", "Экзорцист на удалёнке",
                    "Нужен пушистый магический демон, чтобы не терять профессиональные навыки.", "FLUFFY", "MAGICAL", "AGGRESSIVE"),
            new Order("O26", "CATOLICISM", "Девушка после расставания",
                    "Хочу агрессивного котика с магическими способностями. Приворот на бывшего не нужен, наоборот.", "FLUFFY", "MAGICAL", "AGGRESSIVE"),
            new Order("O27", "CATOLICISM", "Любительница готики",
                    "Мне нужен пушистый агрессивный питомец, который гармонирует с интерьером и периодически открывает портал в ад.", "FLUFFY", "MAGICAL", "AGGRESSIVE"),
            new Order("O28", "HAMFLY", "Работник аэропорта",
                    "Ищу маленькое летающее существо. Желательно дешевле обслуживания самолёта.", "SMALL", "FLYING"),
            new Order("O29", "HAMFLY", "Любительница хомяков",
                    "Мой предыдущий хомяк сбежал. Хочу нового, но теперь хотя бы будет понятно, куда он делся.", "SMALL", "FLYING"),
            new Order("O30", "HAMFLY", "Дедушка",
                    "Нужен маленький домашний питомец, умеющий летать. Чтобы не покупать ему беговое колесо.", "SMALL", "FLYING"),
            new Order("O31", "FROGKING", "Директор управляющей компании",
                    "Ищу умного и агрессивного сотрудника для общения с жильцами.", "SMART", "AGGRESSIVE"),
            new Order("O32", "FROGKING", "Бывший диктатор сказочного королевства",
                    "Нужен достойный преемник. Характер отвратительный, интеллект обязателен.", "SMART", "AGGRESSIVE"),
            new Order("O33", "FROGKING", "Сотрудница деканата",
                    "Хочу умного питомца, который умеет агрессивно отказывать в выдаче справок.", "SMART", "AGGRESSIVE"),
            new Order("O34", "SATANPIGEON", "Владелец балкона",
                    "Нужен агрессивный летающий голубь, который будет гонять других голубей. Осознаю иронию.", "FLYING", "AGGRESSIVE"),
            new Order("O35", "SATANPIGEON", "Сказочный злодей",
                    "Ищу летающего помощника со скверным характером. Вороны слишком много о себе возомнили.", "FLYING", "AGGRESSIVE"),
            new Order("O36", "SATANPIGEON", "Бабушка с батоном",
                    "Нужен агрессивный голубь. Остальные совсем распустились и уже выбирают, какой хлеб им подавать.", "FLYING", "AGGRESSIVE"),
            new Order("O37", "CAPYBARON", "Медиатор",
                    "Ищу умного и спокойного помощника для разрешения конфликтов. Особенно семейных.", "CALM", "SMART"),
            new Order("O38", "CAPYBARON", "Староста группы",
                    "Хочу адекватное существо, способное спокойно поговорить с преподавателем насчёт пересдачи.", "CALM", "SMART"),
            new Order("O39", "MUSHOWL", "Заведующий кафедрой",
                    "Нужен магический питомец с высоким интеллектом. Желательно способный публиковать научные статьи.", "SMART", "MAGICAL"),
            new Order("O40", "MUSHOWL", "Болотная ведьма",
                    "Нужен умный волшебный помощник. Прошлый гриб защитил диссертацию и ушёл работать в другой лес.", "SMART", "MAGICAL"),
            new Order("O41", "HAMORANGE", "Дед Мороз",
                    "Нужно маленькое существо с запахом мандаринов. Олени запахом праздника уже давно не отличаются.", "SMALL", "AROMATIC"),
            new Order("O42", "HAMORANGE", "Парфюмер",
                    "Хочу компактный живой ароматизатор с цитрусовым запахом.", "SMALL", "AROMATIC"),
            new Order("O43", "FROISSANT", "Французский повар",
                    "Ищу водоплавающее существо с ароматом свежей выпечки. Не спрашивайте, зачем.", "AROMATIC", "AQUATIC"),
            new Order("O44", "FROISSANT", "Жена рыбака",
                    "Хочу, чтобы муж привозил с рыбалки что-нибудь, отдалённо напоминающее нормальный завтрак.", "AROMATIC", "AQUATIC"),
            new Order("O45", "CARPFLY", "Директор зоопарка",
                    "Мне нужен питомец, который сможет и плавать, и летать. Бюджет на два вольера не выделили.", "FLYING", "AQUATIC"),
            new Order("O46", "CARPFLY", "Рыбак",
                    "Хочу рыбу, которая сама прилетит ко мне. Надоело сидеть у воды с пяти утра.", "FLYING", "AQUATIC"),
            new Order("O47", "CAPYMUSH", "Лесной шаман",
                    "Нужен спокойный магический помощник. Предыдущий слишком активно взаимодействовал с духами.", "CALM", "MAGICAL"),
            new Order("O48", "CAPYMUSH", "Владелица йога-студии",
                    "Хочу живой символ осознанности, спокойствия и магии.", "CALM", "MAGICAL"),
            new Order("O49", "OWLORANGE", "Организатор праздников",
                    "Ищу умное существо с новогодним ароматом. Дед Мороз пришёл без методички.", "SMART", "AROMATIC"),
            new Order("O50", "OWLORANGE", "Преподаватель",
                    "Мне нужен интеллектуальный цитрусовый сноб, который будет осуждать студентов за пропуски.", "SMART", "AROMATIC"),
            new Order("O51", "CHEESECAT", "Бабушка Зина",
                    "Нужен маленький пушистый котик. Большого кормить дорого.", "FLUFFY", "SMALL"),
            new Order("O52", "CHEESECAT", "Любительница котиков",
                    "Мне нужен маленький пушистый питомец. На холодильник его ставить не собираюсь, если что.", "FLUFFY", "SMALL"),
            new Order("O53", "CUCUMDEMON", "Шеф-повар",
                    "Нужно маленькое агрессивное существо, которое будет охранять запасы солений.", "SMALL", "AGGRESSIVE"),
            new Order("O54", "CUCUMDEMON", "Директор овощной базы",
                    "Нужен маленький охранник с ужасным характером. Службу безопасности сократили.", "SMALL", "AGGRESSIVE"),
            new Order("O55", "HAMPUTER", "Студент ИТИС",
                    "Мне нужен маленький технический помощник. Чтобы пережить дедлайн и наконец распечатать лабораторку.", "SMALL", "TECHNICAL"),
            new Order("O56", "HAMPUTER", "Системный администратор",
                    "Ищу маленького технического специалиста. Зарплата — семечки, график — круглосуточно.", "SMALL", "TECHNICAL"),
            new Order("O57", "OWLSERVER", "Руководитель IT-компании",
                    "Нужен умный технический специалист, который не спит ночью. Оплата опытом.", "SMART", "TECHNICAL"),
            new Order("O58", "OWLSERVER", "Преподаватель ОРИС",
                    "Хочу технологичное существо с интеллектом, способное объяснить многопоточность и собственный сетевой протокол.", "SMART", "TECHNICAL"),
            new Order("O59", "CUCUMCAPY", "Владелец бассейна",
                    "Нужен спокойный водоплавающий питомец, который не будет жаловаться на температуру воды.", "CALM", "AQUATIC"),
            new Order("O60", "CUCUMCAPY", "Пенсионер",
                    "Хочу спокойное домашнее животное, с которым можно вместе принимать ванну и никого не трогать.", "CALM", "AQUATIC")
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

    public static Order getOrderById(String id) {
        for (Order order : ORDERS) {
            if (order.getId().equals(id)) {
                return order;
            }
        }

        return null;
    }

    public static List<Order> selectOrders() {
        List<Creature> creatures = new ArrayList<>(CREATURES);
        Collections.shuffle(creatures);

        List<Order> selectedOrders = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < TOTAL_ORDERS; i++) {
            Creature creature = creatures.get(i);
            List<Order> variants = new ArrayList<>();

            for (Order order : ORDERS) {
                if (order.getCreatureId().equals(creature.getId())) {
                    variants.add(order);
                }
            }

            selectedOrders.add(variants.get(random.nextInt(variants.size())));
        }

        return selectedOrders;
    }
}
