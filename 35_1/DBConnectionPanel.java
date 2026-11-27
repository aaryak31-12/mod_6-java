
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import java.sql.*;

public class DBConnectionPanel extends GridPane {

    private TextField tfDriver =
            new TextField("com.mysql.cj.jdbc.Driver");

    private TextField tfURL =
            new TextField("jdbc:mysql://localhost:3306/staffdb?rewriteBatchedStatements=true");

    private TextField tfUsername = new TextField("root");
    private PasswordField pfPassword = new PasswordField();

    private Label lblStatus = new Label("Not connected");
    private Connection connection;

    public DBConnectionPanel() {

        setPadding(new Insets(10));
        setHgap(10);
        setVgap(10);

        Button btConnect = new Button("Connect to DB");

        add(lblStatus, 0, 0, 2, 1);

        add(new Label("JDBC Driver"), 0, 1);
        add(tfDriver, 1, 1);

        add(new Label("Database URL"), 0, 2);
        add(tfURL, 1, 2);

        add(new Label("Username"), 0, 3);
        add(tfUsername, 1, 3);

        add(new Label("Password"), 0, 4);
        add(pfPassword, 1, 4);

        add(btConnect, 1, 5);

        tfURL.setPrefWidth(280);

        btConnect.setOnAction(e -> connectDB());
    }

    // connecting to the database
    private void connectDB() {
        try {
            Class.forName(tfDriver.getText());

            connection = DriverManager.getConnection(
                    tfURL.getText(),
                    tfUsername.getText(),
                    pfPassword.getText());

            lblStatus.setText("Database connected");

        } catch (ClassNotFoundException | SQLException ex) {
            lblStatus.setText("Connection failed");
            System.out.println(ex.getMessage());
        }
    }

    // returning the database connection
    public Connection getConnection() {
        return connection;
    }
}
