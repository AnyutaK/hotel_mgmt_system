package hotel;
import javafx.beans.property.*;
import java.io.*;

public class Room implements Serializable {
    private int roomNumber;
    private String type;
    private double price;
    private boolean ac;
    private transient BooleanProperty booked;
    public Room(int roomNumber, String type, double price, boolean booked, boolean ac) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.ac = ac;
        this.booked = new SimpleBooleanProperty(booked);
    }
    public int getRoomNumber() { return roomNumber; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public boolean isAc() { return ac; }
    public boolean isBooked() {
        return bookedProperty().get();
    }
    public void setBooked(boolean booked) {
        bookedProperty().set(booked);
    }
    public BooleanProperty bookedProperty() {
        if (this.booked == null) {
            this.booked = new SimpleBooleanProperty(false);
        }
        return this.booked;
    }
    @Override
    public String toString() {
        return String.valueOf(roomNumber);
    }
    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject(); 
        out.writeBoolean(isBooked()); 
    }
    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject(); 
        boolean bookedValue = in.readBoolean(); 
        this.booked = new SimpleBooleanProperty(bookedValue);
    }
}