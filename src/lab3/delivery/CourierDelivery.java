package lab3.delivery;

import java.util.Objects;

public class CourierDelivery extends Delivery {
    private String courierName;

    public CourierDelivery() {
        this("ORD-000", DeliveryStatus.CREATED, "не назначен");
    }

    public CourierDelivery(String orderNumber, String courierName) {
        this(orderNumber, DeliveryStatus.CREATED, courierName);
    }

    public CourierDelivery(String orderNumber, DeliveryStatus status, String courierName) {
        super(orderNumber, status);
        setCourierName(courierName);
    }

    public String getCourierName() {
        return courierName;
    }

    public void setCourierName(String courierName) {
        if (courierName == null || courierName.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя курьера не может быть пустым.");
        }
        this.courierName = courierName.trim();
    }

    public double estimateCost(int floors) {
        if (floors < 0) {
            throw new IllegalArgumentException("Количество этажей не может быть отрицательным.");
        }
        return estimateCost() + floors * 20;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", курьер: " + courierName;
    }

    @Override
    public String toString() {
        return "CourierDelivery{objectCode='" + getObjectCode() + "', orderNumber='" + getOrderNumber()
                + "', status=" + getStatus() + ", courierName='" + courierName + "'}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        CourierDelivery that = (CourierDelivery) obj;
        return Objects.equals(courierName, that.courierName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), courierName);
    }
}
