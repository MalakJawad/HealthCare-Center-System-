package application;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
public class ContactEmployeePage  {

    final Button buttonSend = new Button ("Send");
    final Button buttonBack = new Button ("Back");
    final Label notification = new Label ();
    final TextField subject = new TextField("");
    final TextArea text1 = new TextArea ("");
    String address = " ";
    public BorderPane getContact() {

        ImageView image = new ImageView(new Image("C:\\Users\\Dell\\Desktop/USLFLOGO.png"));
        image.setFitHeight(50);
        image.setFitWidth(200);

        text1.setPromptText("Write a new message ...");
        subject.setPromptText("write your subject ...");
        subject.setFont(Font.font("Verdana", FontWeight.NORMAL, 12));
        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(10,50,50,50));

        //Adding HBox
        HBox hb = new HBox();
        hb.setPadding(new Insets(20,20,20,30));

        //Adding GridPane
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(20,20,20,20));
        gridPane.setHgap(5);
        gridPane.setVgap(5);

        //Implementing Nodes for GridPane
        Label lblTo = new Label("To:");
        final ComboBox emailComboBox = new ComboBox();
        emailComboBox.setMaxWidth(200);
        emailComboBox.getItems().addAll(
                "zahraadiabharake@gmail.com",
                "sajajalil@gmail.com",
                "drmarounabiassaf@gmail.com",
                "drcharbelgemayel@gmail.com",
                "drchadyaboujaoudeh@gmail.com"
        );
        emailComboBox.setPromptText("Email address");
        emailComboBox.setEditable(true);
        emailComboBox.setPrefWidth(400);
        emailComboBox.setOnAction((Event ev) -> {
            address =
                    emailComboBox.getSelectionModel().getSelectedItem().toString();
        });
        final ComboBox priorityComboBox = new ComboBox();
        priorityComboBox.getItems().addAll(
                "Highest",
                "High",
                "Normal",
                "Low",
                "Lowest"
        );

        priorityComboBox.setPromptText("Priority Of Email");
        priorityComboBox.setEditable(true);


        Label lblpriority = new Label("Priority");
        Label lblsubject = new Label("subject");
        lblTo.setTextFill(Color.STEELBLUE);
        lblpriority.setTextFill(Color.STEELBLUE);
        lblsubject.setTextFill(Color.STEELBLUE);
        lblsubject.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblTo.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblpriority.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        //Adding Nodes to GridPane layout
        HBox hboxForButton = new HBox(10);
        hboxForButton.setAlignment(Pos.CENTER);
        hboxForButton.getChildren().addAll(buttonBack,buttonSend);
        buttonBack.setOnAction(e->{
            HomePageAdmin hpa = new HomePageAdmin();
                Scene backhp = new Scene(hpa.buildAdminHomePage(),1100,530);
                LoginPage.stage.setScene(backhp);
                backhp.getStylesheets().add(getClass().getResource("application.css").toExternalForm());


            });

        gridPane.add(lblTo, 0, 0);
        gridPane.add(emailComboBox, 1, 0);
        gridPane.add(lblpriority, 2, 0);
        gridPane.add(priorityComboBox, 3, 0);
        gridPane.add(lblsubject, 0, 1);
        gridPane.add(subject, 1, 1, 3, 1);
        gridPane.add(text1, 0, 2, 4, 1);
        gridPane.add(hboxForButton, 0, 3);
        gridPane.add (notification, 1, 3, 3, 1);
        gridPane.setHgap(10);
        gridPane.setVgap(8);
        buttonSend.setTextFill(Color.WHITE);
        buttonSend.setPrefWidth(100);
        buttonBack.setTextFill(Color.WHITE);
        buttonBack.setPrefWidth(100);
      
        /*buttonSend.setOnAction((ActionEvent e) -> {
           if (emailComboBox.getValue() != null &&
                    !emailComboBox.getValue().toString().isEmpty()){
                notification.setText("Your message was successfully sent"
                        + " to " + address + " ");
                notification.setTextFill(Color.GREEN);
                System.out.println("inside button");
            	
                emailComboBox.setValue(null);
                if (priorityComboBox.getValue() != null &&
                        !priorityComboBox.getValue().toString().isEmpty()){
                    priorityComboBox.setValue(null);
                }
                subject.clear();
                text1.clear();
            }
            else {
                notification.setText("You have not selected a recipient!");
                notification.setTextFill(Color.RED);
            } 
        
        }); */
        buttonSend.setOnAction(e->{
        	System.out.println("inside button");
        	Database db = new Database();
        	db.sendContact(emailComboBox.getValue().toString(), priorityComboBox.getValue().toString(), subject.getText(), text1.getText());
        });
        //Reflection for gridPane


        //DropShadow effect
        //DropShadow dropShadow = new DropShadow();
        // dropShadow.setOffsetX(1);
        //dropShadow.setOffsetY(1);

        //Adding text and DropShadow effect to it
        Text text = new Text("Olive View-Ocala");
        Text text1 = new Text( "\n\nContact page");
        text1.setFont(Font.font("Verdana", FontWeight.BOLD, 20));
        text.setFont(Font.font("Verdana", FontWeight.BOLD, 28));

        // text.setEffect(dropShadow);

        //Adding text to HBox
        VBox vb = new VBox();
        vb.getChildren().addAll(image,text1);
        hb.getChildren().addAll(vb);

        //Add ID's to Nodes
        bp.setId("bp");
        gridPane.setId("root");
        buttonSend.setId("btnLogin");
        buttonBack.setId("btnLogin");
        text.setId("text");
        text1.setId("text");
        //Action for btnLogin



        //Add HBox and GridPane layout to BorderPane Layout
        bp.setTop(hb);
        bp.setCenter(gridPane);

        //Adding BorderPane to the scene and loading CSS
      //  Scene scene = new Scene(bp,800,600);
        return bp;

    }
}