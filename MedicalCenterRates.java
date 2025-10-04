package application;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
public class MedicalCenterRates  {

    final static String[] rooms = new String[]{
            "Internal Medicine Appointment",
            "Physiotherapy Session",
            "Ear Nose Throat Specialist",
            "Neurologist Appointment",
            "Cardioligist Appointment",
            "Dermatoligist Appointment",
            "Radiologist Appointment",
            "Densit Appointment",
            "Take any medicine ",
            "Get any vacccination dose",
    };
    final static Integer[] rates = new Integer[]{
            20, 15, 19, 50,45,90,25,15,50,18,5
    };

    final CheckBox[] cbs = new CheckBox[rooms.length];
    final Text total = new Text("Total: $0");

    Integer sum = 0;

    public BorderPane getCheckout() {


        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(30,50,50,50));

        total.setUnderline(true);
        //Adding HBox
        HBox hb = new HBox();
        hb.setPadding(new Insets(50,30,30,50));
        // Adding Root
        Scene scene = new Scene(new Group());


        total.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        total.setFill(Color.STEELBLUE);

        for (int i = 0; i < rooms.length; i++) {
            final CheckBox cb = cbs[i] = new CheckBox(rooms[i]);
            final Integer rate = rates[i];
            final Tooltip tooltip = new Tooltip("$" + rates[i].toString());
            tooltip.setFont(new Font("Arial", 18));
            cb.setTooltip(tooltip);
            //cb.setStyle("-fx-border-color:lightGray; -fx-border-width: 2px; -fx-border-radius: 1;");
            cb.setFont(Font.font("Verdana", FontWeight.NORMAL , 16));
            cb.selectedProperty().addListener(
                    (ObservableValue<? extends Boolean> ov, Boolean old_val,
                     Boolean new_val) -> {
                        if (cb.isSelected()) {
                            sum = sum + rate;
                        } else {
                            sum = sum - rate;
                        }
                        total.setText("Total: $" + sum.toString());
                    }
            );
        }
        VBox Vtotal = new VBox();
        Button btBack = new Button("Back");
        btBack.setTextFill(Color.WHITE);
        btBack.setFont(Font.font("Verdana", FontWeight.BOLD, 12));
        btBack.setPrefWidth(100);
        btBack.setId("btnLogin");
        btBack.setOnAction(e->{
            HomePage hp = new HomePage();
            Scene backhp = new Scene(hp.buildHome(),1000,545);
            LoginPage.stage.setScene(backhp);
            backhp.getStylesheets().add(getClass().getResource("application.css").toExternalForm());


        });
        HBox hbox = new HBox(60);
        hbox.setAlignment(Pos.CENTER);
        hbox.getChildren().addAll(btBack,total);
        Vtotal.getChildren().addAll(hbox);
        VBox vbox = new VBox();
        Vtotal.setAlignment(Pos.BOTTOM_RIGHT);

        vbox.getChildren().addAll(cbs);
        vbox.setSpacing(20);
        HBox root = new HBox();
        root.getChildren().addAll(vbox);

        root.setSpacing(40);
        root.setPadding(new Insets(30, 10, 10, 30));
        StackPane pane = new StackPane();
        pane.getChildren().add(root);

        //Adding text and DropShadow effect to it
        ImageView logo = new ImageView( new Image("C:\\Users\\Dell\\Desktop/USLFLOGO.png"));
        logo.setFitHeight(70);logo.setFitWidth(200);
        // text.setEffect(dropShadow);

        //Adding text to HBox
        VBox vb = new VBox();
        // vb.setPadding(new Insets(2,1,1,10));
        vb.getChildren().addAll(logo);
        //hb.getChildren().addAll(vb);

        //Add ID's to Nodes
        bp.setId("bp");
        pane.setId("root");


        //Action for btnLogin

        //Add HBox and GridPane layout to BorderPane Layout
        bp.setTop(vb);
        bp.setCenter(pane);
        bp.setBottom(Vtotal);

        return bp;
        //Adding BorderPane to the scene and loading CSS
        //scene = new Scene(bp,600,700);

    }
}