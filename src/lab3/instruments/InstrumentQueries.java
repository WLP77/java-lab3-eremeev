package lab3.instruments;

public class InstrumentQueries {
    public static void printAll(Instrument[] instruments) {
        for (Instrument instrument : instruments) {
            System.out.println(instrument);
        }
    }

    public static void printWoodenMeasuringToolsWithAccuracyHigherThan(Instrument[] instruments, double minAccuracy) {
        System.out.println("Деревянные измерительные инструменты с точностью выше " + minAccuracy + ":");
        boolean found = false;
        for (Instrument instrument : instruments) {
            if (instrument instanceof MeasuringTool measuringTool) {
                if (measuringTool.getMaterial().equalsIgnoreCase("дерево") && measuringTool.getAccuracy() > minAccuracy) {
                    System.out.println(measuringTool.getName());
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("Подходящие инструменты не найдены.");
        }
    }

    public static double averageAccuracyOfMeasuringTools(Instrument[] instruments) {
        double sum = 0;
        int count = 0;
        for (Instrument instrument : instruments) {
            if (instrument instanceof MeasuringTool measuringTool) {
                sum += measuringTool.getAccuracy();
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    public static int maxBatteryLifeOfAccumulatorElectricTools(Instrument[] instruments) {
        int max = 0;
        for (Instrument instrument : instruments) {
            if (instrument instanceof ElectricTool electricTool) {
                if (electricTool.isAccumulatorSource() && electricTool.getBatteryLifeMinutes() > max) {
                    max = electricTool.getBatteryLifeMinutes();
                }
            }
        }
        return max;
    }
}
