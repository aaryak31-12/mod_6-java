
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.*;

public class Exercise34_01 extends Application {

    private TextField tfID = new TextField();
    private TextField tfLastName = new TextField();
    private TextField tfFirstName = new TextField();
    private TextField tfMI = new TextField();
    private TextField tfAddress = new TextField();
    private TextField tfCity = new TextField();
    private TextField tfState = new TextField();
    private TextField tfTelephone = new TextField();
    private TextField tfEmail = new TextField();

    private Label lblStatus = new Label();
    private Connection connection;

    @Override
    public void start(Stage primaryStage) {

        // creating the buttons
        Button btView = new Button("View");
        Button btInsert = new Button("Insert");
        Button btUpdate = new Button("Update");
        Button btClear = new Button("Clear");

        // creating the form
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(10));
        pane.setHgap(10);
        pane.setVgap(8);

        pane.add(new Label("ID"), 0, 0);
        pane.add(tfID, 1, 0);

        pane.add(new Label("Last Name"), 0, 1);
        pane.add(tfLastName, 1, 1);

        pane.add(new Label("First Name"), 0, 2);
        pane.add(tfFirstName, 1, 2);

        pane.add(new Label("MI"), 0, 3);
        pane.add(tfMI, 1, 3);

        pane.add(new Label("Address"), 0, 4);
        pane.add(tfAddress, 1, 4);

        pane.add(new Label("City"), 0, 5);
        pane.add(tfCity, 1, 5);

        pane.add(new Label("State"), 0, 6);
        pane.add(tfState, 1, 6);

        pane.add(new Label("Telephone"), 0, 7);
        pane.add(tfTelephone, 1, 7);

        pane.add(new Label("Email"), 0, 8);
        pane.add(tfEmail, 1, 8);

        // placing the buttons in an HBox
        HBox buttons = new HBox(10);
        buttons.getChildren().addAll(
                btView, btInsert, btUpdate, btClear);
        buttons.setAlignment(Pos.CENTER);

        VBox mainPane = new VBox(10);
        mainPane.setPadding(new Insets(10));
        mainPane.getChildren().addAll(
                lblStatus, pane, buttons);

        // button actions
        btView.setOnAction(e -> viewStaff());
        btInsert.setOnAction(e -> insertStaff());
        btUpdate.setOnAction(e -> updateStaff());
        btClear.setOnAction(e -> clearFields());

        // connecting to the database
        connectDB();

        Scene scene = new Scene(mainPane, 400, 430);
        primaryStage.setTitle("Exercise34_01");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // connecting to the MySQL database
    private void connectDB() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/staffdb",
                    "root",
                    "Password here pls");

            lblStatus.setText("Database connected");

        } catch (SQLException ex) {
            lblStatus.setText("Database connection failed");
            System.out.println(ex.getMessage());
        }
    }

    // viewing a staff member using the ID
    private void viewStaff() {
        if (connection == null) {
            lblStatus.setText("Database not connected");
            return;
        }

        try {
            String sql = "SELECT * FROM Staff WHERE id = ?";
            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, tfID.getText());

            ResultSet result = statement.executeQuery();

            if (result.next()) {
                tfLastName.setText(result.getString("lastName"));
                tfFirstName.setText(result.getString("firstName"));
                tfMI.setText(result.getString("mi"));
                tfAddress.setText(result.getString("address"));
                tfCity.setText(result.getString("city"));
                tfState.setText(result.getString("state"));
                tfTelephone.setText(result.getString("telephone"));
                tfEmail.setText(result.getString("email"));

                lblStatus.setText("Record found");
            } else {
                lblStatus.setText("Record not found");
            }

            result.close();
            statement.close();

        } catch (SQLException ex) {
            lblStatus.setText("Error viewing record");
            System.out.println(ex.getMessage());
        }
    }

    // inserting a new staff member
    private void insertStaff() {
        if (connection == null) {
            lblStatus.setText("Database not connected");
            return;
        }

        if (tfID.getText().trim().isEmpty()) {
            lblStatus.setText("Please enter an ID");
            return;
        }

        try {
            String sql = "INSERT INTO Staff VALUES "
                    + "(?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, tfID.getText());
            statement.setString(2, tfLastName.getText());
            statement.setString(3, tfFirstName.getText());
            statement.setString(4, tfMI.getText());
            statement.setString(5, tfAddress.getText());
            statement.setString(6, tfCity.getText());
            statement.setString(7, tfState.getText());
            statement.setString(8, tfTelephone.getText());
            statement.setString(9, tfEmail.getText());

            statement.executeUpdate();
            statement.close();

            lblStatus.setText("Record inserted successfully");

        } catch (SQLException ex) {
            lblStatus.setText("Error inserting record");
            System.out.println(ex.getMessage());
        }
    }

    // updating an existing staff member
    private void updateStaff() {
        if (connection == null) {
            lblStatus.setText("Database not connected");
            return;
        }

        try {
            String sql = "UPDATE Staff SET lastName = ?, "
                    + "firstName = ?, mi = ?, address = ?, "
                    + "city = ?, state = ?, telephone = ?, "
                    + "email = ? WHERE id = ?";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, tfLastName.getText());
            statement.setString(2, tfFirstName.getText());
            statement.setString(3, tfMI.getText());
            statement.setString(4, tfAddress.getText());
            statement.setString(5, tfCity.getText());
            statement.setString(6, tfState.getText());
            statement.setString(7, tfTelephone.getText());
            statement.setString(8, tfEmail.getText());
            statement.setString(9, tfID.getText());

            int rows = statement.executeUpdate();
            statement.close();

            if (rows > 0) {
                lblStatus.setText("Record updated successfully");
            } else {
                lblStatus.setText("Record not found or unchanged");
            }

        } catch (SQLException ex) {
            lblStatus.setText("Error updating record");
            System.out.println(ex.getMessage());
        }
    }

    // clearing all text fields
    private void clearFields() {
        tfID.clear();
        tfLastName.clear();
        tfFirstName.clear();
        tfMI.clear();
        tfAddress.clear();
        tfCity.clear();
        tfState.clear();
        tfTelephone.clear();
        tfEmail.clear();

        lblStatus.setText("");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
