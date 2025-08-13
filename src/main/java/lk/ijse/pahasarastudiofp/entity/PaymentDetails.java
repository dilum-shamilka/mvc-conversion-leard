package lk.ijse.pahasarastudiofp.entity;

public class PaymentDetails {
    private int paymentId;
    private int appointmentId;
    private double amount;

    public PaymentDetails() {
    }

    public PaymentDetails(int paymentId, int appointmentId, double amount) {
        this.paymentId = paymentId;
        this.appointmentId = appointmentId;
        this.amount = amount;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "PaymentDetails{" +
                "paymentId=" + paymentId +
                ", appointmentId=" + appointmentId +
                ", amount=" + amount +
                '}';
    }
}