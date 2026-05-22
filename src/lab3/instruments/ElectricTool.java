package lab3.instruments;

import java.util.Objects;

public class ElectricTool extends Instrument {
    private String powerSource;
    private int batteryLifeMinutes;

    public ElectricTool() {
        this("Без названия", "сеть", 0);
    }

    public ElectricTool(String name, String powerSource, int batteryLifeMinutes) {
        super(name);
        setPowerSource(powerSource);
        setBatteryLifeMinutes(batteryLifeMinutes);
    }

    public String getPowerSource() {
        return powerSource;
    }

    public void setPowerSource(String powerSource) {
        if (powerSource == null || powerSource.trim().isEmpty()) {
            throw new IllegalArgumentException("Источник питания не может быть пустым.");
        }
        this.powerSource = powerSource.trim();
        if (!isAccumulatorSource()) {
            this.batteryLifeMinutes = 0;
        }
    }

    public int getBatteryLifeMinutes() {
        return batteryLifeMinutes;
    }

    public void setBatteryLifeMinutes(int batteryLifeMinutes) {
        if (batteryLifeMinutes < 0) {
            throw new IllegalArgumentException("Время работы от аккумулятора не может быть отрицательным.");
        }
        if (isAccumulatorSource()) {
            this.batteryLifeMinutes = batteryLifeMinutes;
        } else {
            this.batteryLifeMinutes = 0;
        }
    }

    public boolean isAccumulatorSource() {
        return powerSource != null && powerSource.toLowerCase().contains("аккумулятор");
    }

    @Override
    public String getCategory() {
        return "Электрический инструмент";
    }

    @Override
    public String toString() {
        return getCategory() + "{название='" + getName() + "', источник питания='" + powerSource
                + "', время работы от аккумулятора=" + batteryLifeMinutes + " мин.}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ElectricTool that = (ElectricTool) obj;
        return batteryLifeMinutes == that.batteryLifeMinutes && Objects.equals(powerSource, that.powerSource);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), powerSource, batteryLifeMinutes);
    }
}
