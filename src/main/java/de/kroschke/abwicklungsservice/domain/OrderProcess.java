package de.kroschke.abwicklungsservice.domain;

public class OrderProcess {
    private final String id;
    private final String licensePlate;
    private final String recipientName;

    private PaymentStatus paymentStatus;
    private PrintStatus printStatus;

    public OrderProcess(String id, String licensePlate, String recipientName) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.recipientName = recipientName;
        this.paymentStatus = PaymentStatus.PENDING;
        this.printStatus = PrintStatus.PENDING;
    }

    public String getId() { return id; }
    public String getLicensePlate() { return licensePlate; }
    public String getRecipientName() { return recipientName; }

    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; }

    public PrintStatus getPrintStatus() { return printStatus; }
    public void setPrintStatus(PrintStatus printStatus) { this.printStatus = printStatus; }
}
