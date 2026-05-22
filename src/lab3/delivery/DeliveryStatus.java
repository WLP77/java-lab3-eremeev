package lab3.delivery;

public enum DeliveryStatus {
    CREATED("создана"),
    IN_PROGRESS("выполняется"),
    COMPLETED("завершена");

    private final String title;

    DeliveryStatus(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
