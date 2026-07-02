package hotel;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.beans.property.*;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.BoxBlur;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class MainApp extends Application {
    private TableView<Room> mainTable;
    private TableView<Room> activeOccupancyTable;
    private TableView<Booking> historyTable;
    private ObservableList<Room> roomList = FXCollections.observableArrayList(r ->
            new javafx.beans.Observable[]{r.bookedProperty()});
    private ObservableList<Booking> bookingHistory = FXCollections.observableArrayList();
    public static void main(String[] args) { launch(args); }
    @Override
    public void start(Stage stage) {
        loadFonts();
        roomList.addAll(FileHandler.loadRooms());
        bookingHistory.addAll(FileHandler.loadHistory());
        roomList.addListener((ListChangeListener<Room>) c -> FileHandler.saveRooms(roomList));
        bookingHistory.addListener((ListChangeListener<Booking>) c -> FileHandler.saveHistory(bookingHistory));
        TabPane tabs = new TabPane();
        StackPane dash = createDashboardPane(); 
        VBox room = createRoomPane(); room.getStyleClass().add("rooms-tab");
        ScrollPane book = createBookingPane();
        VBox hist = createHistoryPane(); hist.getStyleClass().add("history-tab");
        tabs.getTabs().addAll(new Tab("Dashboard", dash), new Tab("Rooms", room), new Tab("Booking", book), new Tab("History", hist));
        Scene scene = new Scene(tabs, 1150, 850);
        try { scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm()); } catch (Exception e) {}
        stage.setTitle("OSDL MiniProject| Lab10");
        stage.setScene(scene);
        stage.show();
    }
    private void loadFonts() {
        Font.loadFont(getClass().getResourceAsStream("/fonts/Oswald-Regular.ttf"), 16);
        Font.loadFont(getClass().getResourceAsStream("/fonts/RobotoMono-Regular.ttf"), 14);
    }

    private StackPane createDashboardPane() {
        StackPane root = new StackPane();
        Region bgImage = new Region();
        bgImage.setStyle("-fx-background-image: url('/images/dashbord.jpg'); -fx-background-size: cover; -fx-background-position: center;");
        bgImage.setEffect(new BoxBlur(15, 15, 3));
        VBox content = new VBox(45);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(40));
        Label title = new Label("HOTEL MANAGEMENT SYSTEM");
        title.setStyle("-fx-font-family: 'Oswald'; -fx-font-size: 56px; -fx-font-weight: bold;");
    
        LinearGradient sunsetGradient = new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#FF1493")), 
            new Stop(1, Color.web("#C71585")) 
        );
        title.setTextFill(sunsetGradient);
        DropShadow glow = new DropShadow();
        glow.setColor(Color.WHITE);
        glow.setRadius(45);
        glow.setSpread(0.6);
        title.setEffect(glow);
        VBox statsBox = new VBox(15);
        Label totalRooms = new Label("Total Rooms: 0");
        Label occupiedRooms = new Label("Occupied: 0");
        Label availableRooms = new Label("Available: 0");
        Label revenue = new Label("Total Revenue: ₹0");
        statsBox.getChildren().addAll(totalRooms, occupiedRooms, availableRooms, revenue);
        statsBox.setAlignment(Pos.CENTER_LEFT);
        statsBox.setMaxWidth(420);
        statsBox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.96); -fx-padding: 35; -fx-background-radius: 25; " +
                         "-fx-border-color: #FF69B4; -fx-border-width: 3; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 20, 0, 0, 10);");
        animateValue(totalRooms, "Total Rooms: ", roomList.size());
        animateValue(occupiedRooms, "Occupied: ", (int) roomList.stream().filter(Room::isBooked).count());
        animateValue(availableRooms, "Available: ", (roomList.size() - (int) roomList.stream().filter(Room::isBooked).count()));
        animateValue(revenue, "Total Revenue: ₹", (int)bookingHistory.stream().mapToDouble(Booking::getTotalBill).sum());
        VBox serviceSection = new VBox(20);
        serviceSection.setAlignment(Pos.CENTER);
        serviceSection.setStyle("-fx-background-color: rgba(0, 0, 0, 0.85); -fx-padding: 30; -fx-background-radius: 25; -fx-border-color: rgba(255, 20, 147, 0.5);");
        serviceSection.setMaxWidth(960); 
        Label serviceTitle = new Label("EXCLUSIVE GUEST AMENITIES");
        serviceTitle.setStyle("-fx-text-fill: #FFB6C1; -fx-font-size: 18px; -fx-letter-spacing: 5px; -fx-font-weight: bold;");
        GridPane ribbon = new GridPane();
        ribbon.setHgap(20);
        ribbon.setVgap(15);
        ribbon.setAlignment(Pos.CENTER);
        String[] services = {"WIFI", "BREAKFAST BUFFET", "LAUNDRY", "CLEANING", "EXTRA MATTRESS", "EXTRA PILLOW", "GYM", "SPA & MASSAGE", "AIRPORT PICKUP", "ROOM SERVICE"};
        for (int i = 0; i < services.length; i++) {
            Label tag = new Label(services[i]);
            tag.setMinWidth(160); 
            tag.setAlignment(Pos.CENTER);
            tag.setStyle("-fx-background-color: rgba(255, 20, 147, 0.5); -fx-text-fill: white; -fx-border-color: #FF69B4; " +
                         "-fx-padding: 10 15; -fx-background-radius: 50; -fx-border-radius: 50; -fx-font-size: 12px; -fx-font-weight: bold;");
            ribbon.add(tag, i % 5, i / 5);
        }
        serviceSection.getChildren().addAll(serviceTitle, ribbon);
        content.getChildren().addAll(title, statsBox, serviceSection);
        root.getChildren().addAll(bgImage, content);
        return root;
    }
    private void animateValue(Label label, String prefix, int endValue) {
        IntegerProperty value = new SimpleIntegerProperty(0);
        label.textProperty().bind(value.asString(prefix + "%d"));
        Timeline timeline = new Timeline(
            new KeyFrame(Duration.ZERO, new KeyValue(value, 0)),
            new KeyFrame(Duration.seconds(2), new KeyValue(value, endValue))
        );
        timeline.play();
    }
    private VBox createRoomPane() {
        TextField no = new TextField(); ChoiceBox<String> type = new ChoiceBox<>(FXCollections.observableArrayList("Single", "Double", "Deluxe"));
        type.setValue("Single"); CheckBox ac = new CheckBox("AC Room"); TextField price = new TextField(); Button add = new Button("Add Room");
        mainTable = new TableView<>(roomList); setupRoomColumns(mainTable);

        FilteredList<Room> occupiedList = new FilteredList<>(roomList, Room::isBooked);
        activeOccupancyTable = new TableView<>(occupiedList);
        setupRoomColumns(activeOccupancyTable);        
        add.setOnAction(e -> {
    try {
        roomList.add(new Room(
            Integer.parseInt(no.getText()),
            type.getValue(),
            Double.parseDouble(price.getText()),
            false,
            ac.isSelected()
        ));
        no.clear();
        price.clear();
        refreshAll(); 
    } catch (Exception ex) {
        showAlert("Invalid input");
    }
});
        GridPane g = new GridPane(); g.setHgap(10); g.setVgap(10);
        g.add(new Label("Room No"), 0, 0); g.add(no, 1, 0); g.add(new Label("Type"), 0, 1); g.add(type, 1, 1);
        g.add(new Label("Price"), 0, 2); g.add(price, 1, 2); g.add(ac, 1, 3);
        VBox v = new VBox(15, new Label("Room Management"), mainTable, new Separator(), g, add, new Separator(), new Label("Live Occupancy"), activeOccupancyTable);
        v.setPadding(new Insets(20)); return v;
    }
    private void setupRoomColumns(TableView<Room> t) {
        TableColumn<Room, Integer> c1 = new TableColumn<>("Room"); c1.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getRoomNumber()).asObject());
        TableColumn<Room, String> c2 = new TableColumn<>("Type"); c2.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getType()));
        TableColumn<Room, String> c3 = new TableColumn<>("Price"); c3.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getPrice())));
        TableColumn<Room, String> c4 = new TableColumn<>("AC"); c4.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().isAc() ? "Yes" : "No"));
        TableColumn<Room, String> c5 = new TableColumn<>("Status"); c5.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().isBooked() ? "Occupied" : "Available"));
        t.getColumns().setAll(c1, c2, c3, c4, c5);
    }
    private ScrollPane createBookingPane() {
        TextField name = new TextField(); name.setPromptText("Guest Name");
        TextField phone = new TextField(); phone.setPromptText("Phone Number");
        DatePicker in = new DatePicker(LocalDate.now()); 
        DatePicker out = new DatePicker(LocalDate.now().plusDays(1));
        ComboBox<Room> roomBox = new ComboBox<>(roomList);
        roomBox.setButtonCell(new ListCell<>(){ 
            protected void updateItem(Room r, boolean e){ 
                super.updateItem(r,e); 
                setText(e || r==null ? "Select Room" : "Room "+r.getRoomNumber()); 
            }
        });
        MenuButton extraStuff = new MenuButton("Extra Services");
        CheckMenuItem wifi = new CheckMenuItem("WiFi (₹300)");
        CheckMenuItem breakfast = new CheckMenuItem("Breakfast (₹850)");
        CheckMenuItem laundry = new CheckMenuItem("Laundry (₹400)");
        CheckMenuItem cleaning = new CheckMenuItem("Cleaning (₹350)");
        CheckMenuItem mattress = new CheckMenuItem("Mattress (₹750)");
        CheckMenuItem pillow = new CheckMenuItem("Pillow (₹150)");
        CheckMenuItem gym = new CheckMenuItem("Gym (₹500)");
        CheckMenuItem spa = new CheckMenuItem("Spa (₹1800)");
        CheckMenuItem pickup = new CheckMenuItem("Pickup (₹1000)");
        CheckMenuItem roomService = new CheckMenuItem("Room Service (₹600)");
        extraStuff.getItems().addAll(wifi, breakfast, laundry, cleaning, mattress, pillow, gym, spa, pickup, roomService);
        ComboBox<String> pay = new ComboBox<>(FXCollections.observableArrayList("Cash", "Card", "UPI")); 
        pay.setValue("Cash");
        Button book = new Button("Confirm Booking");
        book.setStyle("-fx-background-color: #FF69B4; -fx-text-fill: white; -fx-background-radius: 5;");
        Button checkout = new Button("Checkout");
        checkout.setStyle("-fx-background-color: #488af4; -fx-text-fill: white; -fx-background-radius: 5;");
        book.setOnAction(e -> {
    Room sel = roomBox.getValue();
    // 1. Basic Selection Validation
            if (sel == null || sel.isBooked()) { 
                showAlert("Please select an available room."); 
                return; 
            }
            if (name.getText().trim().isEmpty() || out.getValue() == null) {
                showAlert("Please fill in Guest Name and Check-Out date.");
                return;
            }

            // 2. Phone Number Verification (Must be exactly 10 digits)
            String phoneNumber = phone.getText().trim();
            if (!phoneNumber.matches("\\d{10}")) {
                showAlert("Phone number must be exactly 10 digits (e.g., 9876543210).");
                return; 
            }

            // 3. Date Verification (Check-out cannot be before or same as check-in)
            long days = ChronoUnit.DAYS.between(in.getValue(), out.getValue());
            if (days <= 0) {
                showAlert("Check-out date must be after the Check-in date.");
                return;
            }
    if (days <= 0) days = 1; 
    double roomSubtotal = days * sel.getPrice();
    double extrasSubtotal = 0;
    StringBuilder extrasList = new StringBuilder();
    CheckMenuItem[] items = {wifi, breakfast, laundry, cleaning, mattress, pillow, gym, spa, pickup, roomService};
    double[] prices = {300, 850, 400, 350, 750, 150, 500, 1800, 1000, 600};
    String[] names = {"WiFi", "Breakfast", "Laundry", "Cleaning", "Mattress", "Pillow", "Gym", "Spa", "Pickup", "Room Srv"};
    for (int i = 0; i < items.length; i++) {
        if (items[i].isSelected()) {
            extrasSubtotal += prices[i];
            extrasList.append("- ").append(names[i]).append(": ₹").append(prices[i]).append("\n");
        }
    }
    double subtotal = roomSubtotal + extrasSubtotal;
    double gst = subtotal * 0.18;
    double finalTotal = subtotal + gst;
    String billMessage = String.format(
        "GUEST: %s\n" +
        "ROOM: %d (%s)\n" +
        "STAY: %d Day(s)\n\n" +
        "\nCHARGES\n" +
        "Room Total: ₹%.2f\n" +
        "Extras Total: ₹%.2f\n" +
        "%s" +
        "\n" +
        "Subtotal: ₹%.2f\n" +
        "GST (18%%): ₹%.2f\n" +
        "\n" +
        "FINAL BILL: ₹%.2f\n" +
        "Payment: %s",
        name.getText(), sel.getRoomNumber(), sel.getType(), days,
        roomSubtotal, extrasSubtotal, extrasList.toString(),
        subtotal, gst, finalTotal, pay.getValue()
    );
    bookingHistory.add(new Booking(
        sel.getRoomNumber(), name.getText(), phone.getText(), 
        in.getValue().toString(), out.getValue().toString(), 
        pay.getValue(), finalTotal
    ));
    sel.setBooked(true);
    refreshAll();
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Booking Confirmed");
    alert.setHeaderText("Invoice for Room " + sel.getRoomNumber());
    TextArea area = new TextArea(billMessage);
    area.setEditable(false);
    area.setPrefHeight(350);
    area.setStyle("-fx-font-family: 'Roboto Mono'; -fx-font-size: 13px;");
    alert.getDialogPane().setContent(area);
    alert.getDialogPane().getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
    alert.getDialogPane().getStyleClass().add("booking-alert");
    alert.showAndWait();
});
    checkout.setOnAction(e -> { 
    Room sel = roomBox.getValue(); 
    if (sel != null && sel.isBooked()) { 
        sel.setBooked(false); 
        refreshAll(); 
        showAlert("Room " + sel.getRoomNumber() + " has been checked out successfully.");
    } else {
        showAlert("Select an occupied room to checkout.");
    }
    } );        
        GridPane g = new GridPane(); 
        g.setHgap(15); g.setVgap(15); 
        g.setAlignment(Pos.CENTER);
        String labelStyle = "-fx-font-family: 'Oswald'; -fx-font-size: 15px; -fx-text-fill: #444;";
        Label l1 = new Label("GUEST NAME"); l1.setStyle(labelStyle); g.add(l1, 0, 0); g.add(name, 1, 0);
        Label l2 = new Label("PHONE"); l2.setStyle(labelStyle); g.add(l2, 0, 1); g.add(phone, 1, 1);
        Label l3 = new Label("ROOM"); l3.setStyle(labelStyle); g.add(l3, 0, 2); g.add(roomBox, 1, 2);
        Label l4 = new Label("CHECK-IN"); l4.setStyle(labelStyle); g.add(l4, 0, 3); g.add(in, 1, 3);
        Label l5 = new Label("CHECK-OUT"); l5.setStyle(labelStyle); g.add(l5, 0, 4); g.add(out, 1, 4);
        Label l6 = new Label("EXTRAS"); l6.setStyle(labelStyle); g.add(l6, 0, 5); g.add(extraStuff, 1, 5);
        Label l7 = new Label("PAYMENT"); l7.setStyle(labelStyle); g.add(l7, 0, 6); g.add(pay, 1, 6);
        HBox btnBox = new HBox(10, book, checkout);
        btnBox.setAlignment(Pos.CENTER_LEFT);
        g.add(btnBox, 1, 7);
        ImageView bImg = new ImageView();
        try { bImg.setImage(new Image(getClass().getResourceAsStream("/images/reception.jpeg"))); } catch(Exception e){}
        bImg.setFitWidth(380); bImg.setPreserveRatio(true);
        HBox wrapper = new HBox(50, g, bImg);
        wrapper.setAlignment(Pos.CENTER); 
        wrapper.setPadding(new Insets(50));
        wrapper.getStyleClass().add("booking-tab"); 
        ScrollPane sp = new ScrollPane(wrapper);
        sp.setFitToWidth(true); sp.setFitToHeight(true);
        sp.setStyle("-fx-background-color: transparent; -fx-background: transparent;"); 
        return sp;
    }
    private VBox createHistoryPane() {
    historyTable = new TableView<>(bookingHistory);
    TableColumn<Booking, Integer> c1 = new TableColumn<>("Room");
    c1.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getRoomNo()).asObject());
    TableColumn<Booking, String> c2 = new TableColumn<>("Name");
    c2.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getName()));
    TableColumn<Booking, String> c3 = new TableColumn<>("Check-In");
    c3.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCheckIn()));
    TableColumn<Booking, String> c4 = new TableColumn<>("Check-Out");
    c4.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCheckOut()));
    TableColumn<Booking, String> c5 = new TableColumn<>("Total");
    c5.setCellValueFactory(d -> new SimpleStringProperty("₹" + d.getValue().getTotalBill()));
    historyTable.getColumns().setAll(c1, c2, c3, c4, c5);
    VBox.setVgrow(historyTable, Priority.ALWAYS);
    VBox content = new VBox(20, historyTable);
    content.setPadding(new Insets(20));
    content.setAlignment(Pos.TOP_CENTER);
    return content;}
private void refreshAll() {
    if (mainTable != null) mainTable.refresh();
    if (activeOccupancyTable != null) activeOccupancyTable.refresh();
    if (historyTable != null) historyTable.refresh();
}    private void showAlert(String msg) { new Alert(Alert.AlertType.INFORMATION, msg).show(); }
}