package hotel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String ROOM_FILE = "rooms.dat";
    private static final String HISTORY_FILE = "history.dat";
    public static ObservableList<Room> loadRooms() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ROOM_FILE))) {
            ArrayList<Room> list = (ArrayList<Room>) ois.readObject();
            return FXCollections.observableArrayList(list);
        } catch (Exception e) {
            return FXCollections.observableArrayList();
        }
    }
    public static void saveRooms(ObservableList<Room> rooms) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ROOM_FILE))) {
            oos.writeObject(new ArrayList<>(rooms));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static ObservableList<Booking> loadHistory() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(HISTORY_FILE))) {
            ArrayList<Booking> list = (ArrayList<Booking>) ois.readObject();
            return FXCollections.observableArrayList(list);
        } catch (Exception e) {
            return FXCollections.observableArrayList();
        }
    }
    public static void saveHistory(ObservableList<Booking> history) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(HISTORY_FILE))) {
            oos.writeObject(new ArrayList<>(history));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}