package lab3.app;

import lab3.contracts.Describable;
import lab3.delivery.CourierDelivery;
import lab3.delivery.Delivery;
import lab3.delivery.DeliveryStatus;
import lab3.delivery.ExpressCourierDelivery;
import lab3.instruments.ElectricTool;
import lab3.instruments.HandTool;
import lab3.instruments.Instrument;
import lab3.instruments.InstrumentQueries;
import lab3.instruments.MeasuringTool;

public class javalab3eremeev {
    public static void main(String[] args) {
        Instrument[] instruments = createInstruments();

        System.out.println("=== Часть 1. Просмотр массива инструментов ===");
        InstrumentQueries.printAll(instruments);

        System.out.println();
        System.out.println("=== Часть 2. Запросы с динамической идентификацией типов ===");
        InstrumentQueries.printWoodenMeasuringToolsWithAccuracyHigherThan(instruments, 0.6);
        System.out.printf("Средняя точность измерительных инструментов: %.2f%n",
                InstrumentQueries.averageAccuracyOfMeasuringTools(instruments));
        System.out.println("Максимальное время работы аккумуляторного электрического инструмента: "
                + InstrumentQueries.maxBatteryLifeOfAccumulatorElectricTools(instruments) + " мин.");

        System.out.println();
        System.out.println("=== Часть 3. Интерфейс, enum, пакеты, перегрузка и инициализатор ===");
        demonstrateAdditionalHierarchy();
    }

    private static Instrument[] createInstruments() {
        return new Instrument[] {
                new Instrument("Многофункциональная насадка"),
                new HandTool("Молоток столярный", "сталь"),
                new HandTool("Отвертка крестовая", "сталь"),
                new HandTool("Киянка", "дерево"),
                new HandTool("Ножовка", "сталь"),
                new HandTool("Шпатель", "пластик"),
                new ElectricTool("Дрель", "сеть", 90),
                new ElectricTool("Шуруповерт", "аккумулятор", 120),
                new ElectricTool("Лобзик", "сеть", 60),
                new ElectricTool("Гравер", "аккумулятор", 75),
                new ElectricTool("Шлифмашина", "аккумулятор", 95),
                new ElectricTool("Паяльник", "сеть", 30),
                new MeasuringTool("Деревянная линейка", "дерево", "мм", 0.8),
                new MeasuringTool("Складной метр", "дерево", "см", 0.7),
                new MeasuringTool("Рулетка", "пластик", "мм", 0.9),
                new MeasuringTool("Штангенциркуль", "сталь", "мм", 0.95),
                new MeasuringTool("Угольник столярный", "дерево", "градусы", 0.65),
                new MeasuringTool("Лазерный уровень", "пластик", "мм", 0.98),
                new MeasuringTool("Транспортир", "пластик", "градусы", 0.75),
                new MeasuringTool("Деревянный шаблон", "дерево", "мм", 0.5)
        };
    }

    private static void demonstrateAdditionalHierarchy() {
        Describable[] deliveries = new Describable[] {
                new Delivery("ORD-101", DeliveryStatus.CREATED),
                new CourierDelivery("ORD-102", DeliveryStatus.IN_PROGRESS, "Иван"),
                new ExpressCourierDelivery("ORD-103", DeliveryStatus.IN_PROGRESS, "Олег", 5),
                new ExpressCourierDelivery("ORD-104", DeliveryStatus.COMPLETED, "Анна", 3)
        };

        for (Describable delivery : deliveries) {
            System.out.println(delivery.getDescription());
        }

        Delivery basicDelivery = new Delivery("ORD-200");
        CourierDelivery courierDelivery = new CourierDelivery("ORD-201", "Мария");
        ExpressCourierDelivery expressDelivery = new ExpressCourierDelivery("ORD-202", "Павел", 4);

        System.out.println("Базовая стоимость: " + basicDelivery.estimateCost());
        System.out.println("Стоимость по расстоянию: " + basicDelivery.estimateCost(5));
        System.out.println("Стоимость с тарифом: " + basicDelivery.estimateCost(5, 45));
        System.out.println("Стоимость подъема курьером: " + courierDelivery.estimateCost(3));
        System.out.println("Стоимость срочной доставки: " + expressDelivery.estimateCost(5, 45, 1.7));
    }
}
