
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.stage.Modality;
import java.sql.*;

public class Exercise35_01 extends Application {

    private Connection connection;
    private TextArea taOutput = new TextArea();
    private Label lblStatus = new Label("Not connected");

    @Override
    public void start(Stage primaryStage) {

        Button btConnect = new Button("Connect to Database");
        Button btBatch = new Button("Batch Update");
        Button btNonBatch = new Button("Non-Batch Update");

        taOutput.setEditable(false);

        //top section
        HBox topPane = new HBox(10);
        topPane.getChildren().addAll(lblStatus, btConnect);
        topPane.setAlignment(Pos.CENTER);

        //bottom section
        HBox bottomPane = new HBox(10);
        bottomPane.getChildren().addAll(btBatch, btNonBatch);
        bottomPane.setAlignment(Pos.CENTER);

        // main layout
        BorderPane pane = new BorderPane();
        pane.setPadding(new Insets(10));
        pane.setTop(topPane);
        pane.setCenter(taOutput);
        pane.setBottom(bottomPane);

        BorderPane.setMargin(taOutput, new Insets(10, 0, 10, 0));

        // button actions
        btConnect.setOnAction(e -> showConnectionDialog());
        btBatch.setOnAction(e -> batchUpdate());
        btNonBatch.setOnAction(e -> nonBatchUpdate());

        Scene scene = new Scene(pane, 500, 300);

        primaryStage.setTitle("Exercise35_01");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // displaying the database connection dialog
    private void showConnectionDialog() {

        Stage dialog = new Stage();
        dialog.setTitle("Connect to DB");
        dialog.initModality(Modality.APPLICATION_MODAL);

        DBConnectionPanel connectionPanel =
                new DBConnectionPanel();

        Button btClose = new Button("Close Dialog");

        VBox pane = new VBox(10);
        pane.setPadding(new Insets(10));
        pane.setAlignment(Pos.CENTER);
        pane.getChildren().addAll(connectionPanel, btClose);

        btClose.setOnAction(e -> dialog.close());

        dialog.setScene(new Scene(pane, 470, 300));
        dialog.showAndWait();

        if (connectionPanel.getConnection() != null) {
            connection = connectionPanel.getConnection();
            lblStatus.setText("Database connected");
        }
    }

    // inserting 1000 records using batch updates
    private void batchUpdate() {

        if (connection == null) {
            lblStatus.setText("Connect to database first");
            return;
        }

        try {
            String sql = "INSERT INTO Temp VALUES (?, ?, ?)";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            long startTime = System.currentTimeMillis();

            for (int i = 0; i < 1000; i++) {

                statement.setDouble(1, Math.random());
                statement.setDouble(2, Math.random());
                statement.setDouble(3, Math.random());

                statement.addBatch();
            }

            statement.executeBatch();

            long endTime = System.currentTimeMillis();

            statement.close();

            lblStatus.setText("Batch update succeeded");

            taOutput.appendText("Batch update completed\n");
            taOutput.appendText("1000 records inserted\n");
            taOutput.appendText("The elapsed time is "
                    + (endTime - startTime) + " milliseconds\n\n");

        } catch (SQLException ex) {
            lblStatus.setText("Batch update failed");
            System.out.println(ex.getMessage());
        }
    }

    // inserting 1000 records without batch updates
    private void nonBatchUpdate() {

        if (connection == null) {
            lblStatus.setText("Connect to database first");
            return;
        }

        try {
            String sql = "INSERT INTO Temp VALUES (?, ?, ?)";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            long startTime = System.currentTimeMillis();

            for (int i = 0; i < 1000; i++) {

                statement.setDouble(1, Math.random());
                statement.setDouble(2, Math.random());
                statement.setDouble(3, Math.random());

                statement.executeUpdate();
            }

            long endTime = System.currentTimeMillis();

            statement.close();

            lblStatus.setText("Non-batch update succeeded");

            taOutput.appendText("Non-Batch update completed\n");
            taOutput.appendText("1000 records inserted\n");
            taOutput.appendText("The elapsed time is "
                    + (endTime - startTime) + " milliseconds\n\n");

        } catch (SQLException ex) {
            lblStatus.setText("Non-batch update failed");
            System.out.println(ex.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
