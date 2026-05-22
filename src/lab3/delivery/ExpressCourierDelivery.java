package lab3.delivery;

import java.util.Objects;

public class ExpressCourierDelivery extends CourierDelivery {
    private int priorityLevel;

    public ExpressCourierDelivery() {
        this("ORD-000", DeliveryStatus.CREATED, "не назначен", 1);
    }

    public ExpressCourierDelivery(String orderNumber, String courierName, int priorityLevel) {
        this(orderNumber, DeliveryStatus.CREATED, courierName, priorityLevel);
    }

    public ExpressCourierDelivery(String orderNumber, DeliveryStatus status, String courierName, int priorityLevel) {
        super(orderNumber, status, courierName);
        setPriorityLevel(priorityLevel);
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(int priorityLevel) {
        if (priorityLevel < 1 || priorityLevel > 5) {
            throw new IllegalArgumentException("Приоритет должен быть в диапазоне от 1 до 5.");
        }
        this.priorityLevel = priorityLevel;
    }

    public double estimateCost(double distanceKm, double ratePerKm, double expressCoefficient) {
        if (expressCoefficient < 1) {
            throw new IllegalArgumentException("Коэффициент срочности должен быть не меньше 1.");
        }
        return estimateCost(distanceKm, ratePerKm) * expressCoefficient;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", срочная доставка, приоритет: " + priorityLevel;
    }

    @Override
    public String toString() {
        return "ExpressCourierDelivery{objectCode='" + getObjectCode() + "', orderNumber='" + getOrderNumber()
                + "', status=" + getStatus() + ", courierName='" + getCourierName()
                + "', priorityLevel=" + priorityLevel + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ExpressCourierDelivery that = (ExpressCourierDelivery) obj;
        return priorityLevel == that.priorityLevel;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), priorityLevel);
    }
}
