public class Booking {
    private String customerName;
    private int roomNumber;
    private String paymentStatus;

    public Booking(String customerName, int roomNumber, String paymentStatus) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.paymentStatus = paymentStatus;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName +
                " | Room: " + roomNumber +
                " | Payment: " + paymentStatus;
    }
}
