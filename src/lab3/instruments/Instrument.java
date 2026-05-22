package lab3.instruments;

import java.util.Objects;

public class Instrument {
    private String name;

    public Instrument() {
        this("Без названия");
    }

    public Instrument(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название инструмента не может быть пустым.");
        }
        this.name = name.trim();
    }

    public String getCategory() {
        return "Инструмент";
    }

    @Override
    public String toString() {
        return getCategory() + "{название='" + name + "'}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Instrument that = (Instrument) obj;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
