package lab3.instruments;

import java.util.Objects;

public class HandTool extends Instrument {
    private String material;

    public HandTool() {
        this("Без названия", "не указан");
    }

    public HandTool(String name, String material) {
        super(name);
        setMaterial(material);
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        if (material == null || material.trim().isEmpty()) {
            throw new IllegalArgumentException("Материал ручного инструмента не может быть пустым.");
        }
        this.material = material.trim();
    }

    @Override
    public String getCategory() {
        return "Ручной инструмент";
    }

    @Override
    public String toString() {
        return getCategory() + "{название='" + getName() + "', материал='" + material + "'}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        HandTool handTool = (HandTool) obj;
        return Objects.equals(material, handTool.material);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), material);
    }
}
