package lab3.instruments;

import java.util.Objects;

public class MeasuringTool extends HandTool {
    private String units;
    private double accuracy;

    public MeasuringTool() {
        this("Без названия", "не указан", "ед.", 1.0);
    }

    public MeasuringTool(String name, String material, String units, double accuracy) {
        super(name, material);
        setUnits(units);
        setAccuracy(accuracy);
    }

    public String getUnits() {
        return units;
    }

    public void setUnits(String units) {
        if (units == null || units.trim().isEmpty()) {
            throw new IllegalArgumentException("Единицы измерения не могут быть пустыми.");
        }
        this.units = units.trim();
    }

    public double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(double accuracy) {
        if (accuracy <= 0) {
            throw new IllegalArgumentException("Точность должна быть положительным числом.");
        }
        this.accuracy = accuracy;
    }

    @Override
    public String getCategory() {
        return "Измерительный инструмент";
    }

    @Override
    public String toString() {
        return getCategory() + "{название='" + getName() + "', материал='" + getMaterial()
                + "', единицы измерения='" + units + "', точность=" + accuracy + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        MeasuringTool that = (MeasuringTool) obj;
        return Double.compare(that.accuracy, accuracy) == 0 && Objects.equals(units, that.units);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), units, accuracy);
    }
}
