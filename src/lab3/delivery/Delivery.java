package lab3.delivery;

import lab3.contracts.Describable;
import java.util.Objects;

public class Delivery implements Describable {
    private static int counter = 0;
    private String objectCode;
    private String orderNumber;
    private DeliveryStatus status;

    {
        counter++;
        objectCode = "D-" + counter;
    }

    public Delivery() {
        this("ORD-000", DeliveryStatus.CREATED);
    }

    public Delivery(String orderNumber) {
        this(orderNumber, DeliveryStatus.CREATED);
    }

    public Delivery(String orderNumber, DeliveryStatus status) {
        setOrderNumber(orderNumber);
        setStatus(status);
    }

    public String getObjectCode() {
        return objectCode;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        if (orderNumber == null || orderNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Номер заказа не может быть пустым.");
        }
        this.orderNumber = orderNumber.trim();
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public void setStatus(DeliveryStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Статус доставки должен быть задан.");
        }
        this.status = status;
    }

    public double estimateCost() {
        return 200;
    }

    public double estimateCost(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Расстояние не может быть отрицательным.");
        }
        return estimateCost() + distanceKm * 30;
    }

    public double estimateCost(double distanceKm, double ratePerKm) {
        if (distanceKm < 0 || ratePerKm < 0) {
            throw new IllegalArgumentException("Расстояние и тариф не могут быть отрицательными.");
        }
        return estimateCost() + distanceKm * ratePerKm;
    }

    @Override
    public String getDescription() {
        return "Доставка " + orderNumber + ", статус: " + status.getTitle();
    }

    @Override
    public String toString() {
        return "Delivery{objectCode='" + objectCode + "', orderNumber='" + orderNumber
                + "', status=" + status + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Delivery delivery = (Delivery) obj;
        return Objects.equals(orderNumber, delivery.orderNumber) && status == delivery.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderNumber, status);
    }
}
