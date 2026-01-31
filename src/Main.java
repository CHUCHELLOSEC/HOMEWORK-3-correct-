public class Main {
    public static void main(String[] args) {
        // Задача 1 - исправлено: вывод на русском языке в точном формате "скорректировано"
        System.out.println("Задача 1:");
        int intVar = 40000;
        byte byteVar = 22;
        short shortVar = 30000;
        long longVar = 100000L;
        float floatVar = 3.75f;
        double doubleVar = 123.456;

        System.out.println("Значение переменной intVar с типом int равно " + intVar);
        System.out.println("Значение переменной byteVar с типом byte равно " + byteVar);
        System.out.println("Значение переменной shortVar с типом short равно " + shortVar);
        System.out.println("Значение переменной longVar с типом long равно " + longVar);
        System.out.println("Значение переменной floatVar с типом float равно " + floatVar);
        System.out.println("Значение переменной doubleVar с типом double равно " + doubleVar);

        // Задача 2 - исправлено: корректные типы с суффиксами "скорректировано"
        System.out.println("\nЗадача 2:");
        double value1 = 27.12;
        long value2 = 987678965549L;  // Добавлен суффикс L
        float value3 = 2.786f;        // Запятая заменена на точку, добавлен суффикс f
        short value4 = 569;
        short value5 = -159;
        int value6 = 27897;
        byte value7 = 67;

        // Проверочный вывод для задачи 2 (не обязательный, но для наглядности) "скорректировано"
        System.out.println("Все переменные инициализированы с корректными типами:");
        System.out.println("double value1 = " + value1);
        System.out.println("long value2 = " + value2);
        System.out.println("float value3 = " + value3);
        System.out.println("short value4 = " + value4);
        System.out.println("short value5 = " + value5);
        System.out.println("int value6 = " + value6);
        System.out.println("byte value7 = " + value7);

        // Задача 3 - исправлено: точный формат вывода как в задании "скорректировано"
        System.out.println("\nЗадача 3:");
        int studentsLudmila = 23;
        int studentsAnna = 27;
        int studentsEkaterina = 30;
        int totalPaper = 480;

        int totalStudents = studentsLudmila + studentsAnna + studentsEkaterina;
        int paperPerStudent = totalPaper / totalStudents;

        System.out.println("На каждого ученика рассчитано " + paperPerStudent + " листов бумаги");

        // Задача 4 "скорректировано"
        System.out.println("\nЗадача 4:");
        int bottlesPer2Min = 16;
        int bottlesPerMinute = bottlesPer2Min / 2;

        int minutes20 = 20;
        int bottles20 = bottlesPerMinute * minutes20;
        System.out.println("За 20 минут машина произвела " + bottles20 + " штук бутылок");

        int minutesDay = 24 * 60;
        int bottlesDay = bottlesPerMinute * minutesDay;
        System.out.println("За сутки машина произвела " + bottlesDay + " штук бутылок");

        int minutes3Days = 3 * minutesDay;
        int bottles3Days = bottlesPerMinute * minutes3Days;
        System.out.println("За 3 дня машина произвела " + bottles3Days + " штук бутылок");

        int minutesMonth = 30 * minutesDay;
        int bottlesMonth = bottlesPerMinute * minutesMonth;
        System.out.println("За 1 месяц машина произвела " + bottlesMonth + " штук бутылок");

        // Задача 5 "скорректировано"
        System.out.println("\nЗадача 5:");
        int totalCans = 120;
        int whitePerClass = 2;
        int brownPerClass = 4;

        int classes = totalCans / (whitePerClass + brownPerClass);
        int whiteCans = classes * whitePerClass;
        int brownCans = classes * brownPerClass;

        System.out.println("В школе, где " + classes + " классов, нужно " +
                whiteCans + " банок белой краски и " +
                brownCans + " банок коричневой краски");

        // Задача 6 "скорректировано"
        System.out.println("\nЗадача 6:");
        int bananasCount = 5;
        int bananaWeight = 80;
        int bananasTotal = bananasCount * bananaWeight;

        int milkMl = 200;
        double milkGramsPer100Ml = 105;
        double milkTotal = (milkMl / 100.0) * milkGramsPer100Ml;

        int iceCreamCount = 2;
        int iceCreamWeight = 100;
        int iceCreamTotal = iceCreamCount * iceCreamWeight;

        int eggsCount = 4;
        int eggWeight = 70;
        int eggsTotal = eggsCount * eggWeight;

        double totalGrams = bananasTotal + milkTotal + iceCreamTotal + eggsTotal;
        double totalKg = totalGrams / 1000;

        System.out.println("Вес спортзавтрака: " + totalGrams + " грамм или " + totalKg + " кг");

        // Задача 7 "скорректировано"
        System.out.println("\nЗадача 7:");
        int weightToLose = 7000; // 7 кг в граммах
        int minLossPerDay = 250;
        int maxLossPerDay = 500;

        int daysMin = weightToLose / minLossPerDay;
        int daysMax = weightToLose / maxLossPerDay;
        int averageDays = (daysMin + daysMax) / 2;

        System.out.println("Если терять по 250 грамм в день, потребуется " + daysMin + " дней");
        System.out.println("Если терять по 500 грамм в день, потребуется " + daysMax + " дней");
        System.out.println("В среднем потребуется " + averageDays + " дней");

        // Задача 8 "скорректировано"
        System.out.println("\nЗадача 8:");
        double mashaSalary = 67760.0;
        double denisSalary = 83690.0;
        double kristinaSalary = 76230.0;

        double increase = 0.10;

        double mashaNewSalary = mashaSalary * (1 + increase);
        double denisNewSalary = denisSalary * (1 + increase);
        double kristinaNewSalary = kristinaSalary * (1 + increase);

        double mashaAnnualDiff = (mashaNewSalary - mashaSalary) * 12;
        double denisAnnualDiff = (denisNewSalary - denisSalary) * 12;
        double kristinaAnnualDiff = (kristinaNewSalary - kristinaSalary) * 12;

        System.out.println("Маша теперь получает " + mashaNewSalary + " рублей. Годовой доход вырос на " + mashaAnnualDiff + " рублей");
        System.out.println("Денис теперь получает " + denisNewSalary + " рублей. Годовой доход вырос на " + denisAnnualDiff + " рублей");
        System.out.println("Кристина теперь получает " + kristinaNewSalary + " рублей. Годовой доход вырос на " + kristinaAnnualDiff + " рублей");
    }
}