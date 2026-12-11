package ru.raspisanie.widget;

/**
 * ВАШЕ РАСПИСАНИЕ. Меняйте здесь названия предметов, кабинеты и время звонков.
 *
 * Номер цвета: 0 фиолетовый, 1 зелёный, 2 оранжевый, 3 синий, 4 жёлтый.
 * Номер звонка: индекс в TIMES (0 = первый урок).
 * В виджете помещается до 8 уроков в день.
 */
final class ScheduleData {

    static final class Lesson {
        final int color;
        final String name;
        final String room;
        final int bell;

        Lesson(int color, String name, String room, int bell) {
            this.color = color;
            this.name = name;
            this.room = room;
            this.bell = bell;
        }
    }

    static final class Day {
        final String shortName;
        final String fullName;
        final Lesson[] lessons;

        Day(String shortName, String fullName, Lesson[] lessons) {
            this.shortName = shortName;
            this.fullName = fullName;
            this.lessons = lessons;
        }
    }

    /** Время начала и конца каждого урока. */
    static final String[][] TIMES = {
            {"08:30", "09:15"},
            {"09:25", "10:10"},
            {"10:20", "11:05"},
            {"11:25", "12:10"},
            {"12:20", "13:05"},
            {"13:15", "14:00"},
            {"14:10", "14:55"},
            {"15:05", "15:50"}
    };

    /** Цвета полосок слева у уроков (в порядке номеров цвета). */
    static final int[] BARS = {0xFF6B4FD8, 0xFF1F9D63, 0xFFE0662F, 0xFF2477C9, 0xFFC99A0B};

    private static Lesson L(int color, String name, String room, int bell) {
        return new Lesson(color, name, room, bell);
    }

    static final Day[] DAYS = {
            new Day("Пн", "Понедельник", new Lesson[]{
                    L(0, "Математика", "каб. 214", 0),
                    L(1, "Русский язык", "каб. 118", 1),
                    L(2, "Литература", "каб. 118", 2),
                    L(3, "Физика", "каб. 305", 3),
                    L(4, "Английский", "каб. 210", 4),
                    L(1, "Физкультура", "спортзал", 5)
            }),
            new Day("Вт", "Вторник", new Lesson[]{
                    L(2, "История", "каб. 112", 0),
                    L(0, "Алгебра", "каб. 214", 1),
                    L(3, "Химия", "каб. 301", 2),
                    L(4, "Английский", "каб. 210", 3),
                    L(1, "Биология", "каб. 303", 4)
            }),
            new Day("Ср", "Среда", new Lesson[]{
                    L(1, "Русский язык", "каб. 118", 0),
                    L(0, "Геометрия", "каб. 214", 1),
                    L(3, "Физика", "каб. 305", 2),
                    L(2, "География", "каб. 220", 3),
                    L(4, "Информатика", "каб. 401", 4),
                    L(1, "Физкультура", "спортзал", 5)
            }),
            new Day("Чт", "Четверг", new Lesson[]{
                    L(0, "Алгебра", "каб. 214", 0),
                    L(2, "Литература", "каб. 118", 1),
                    L(4, "Английский", "каб. 210", 2),
                    L(3, "Химия", "каб. 301", 3),
                    L(1, "Обществознание", "каб. 112", 4)
            }),
            new Day("Пт", "Пятница", new Lesson[]{
                    L(0, "Математика", "каб. 214", 0),
                    L(3, "Физика", "каб. 305", 1),
                    L(1, "Биология", "каб. 303", 2),
                    L(2, "История", "каб. 112", 3),
                    L(4, "Музыка", "каб. 105", 4)
            }),
            new Day("Сб", "Суббота", new Lesson[]{
                    L(4, "Информатика", "каб. 401", 0),
                    L(2, "Изобразительное искусство", "каб. 107", 1),
                    L(1, "Классный час", "каб. 214", 2),
                    L(3, "Секция", "спортзал", 3)
            })
    };

    private ScheduleData() {
    }
}
