package hotel;
import java.io.Serializable;

public class Booking implements Serializable {
    private int roomNo;
    private String name;
    private String phone;
    private String checkIn;
    private String checkOut;
    private String paymentMode;
    private double totalBill;

    public Booking(int roomNo, String name, String phone,String checkIn, String checkOut,String paymentMode, double totalBill) {
        this.roomNo = roomNo;
        this.name = name;
        this.phone = phone;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.paymentMode = paymentMode;
        this.totalBill = totalBill;
    }

    public int getRoomNo() { return roomNo; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getCheckIn() { return checkIn; }
    public String getCheckOut() { return checkOut; }
    public String getPaymentMode() { return paymentMode; }
    public double getTotalBill() { return totalBill; }
}