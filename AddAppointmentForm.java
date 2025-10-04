package application;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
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
import javafx.scene.control.*;

public class AddAppointmentForm  {


    String gender="";
    public BorderPane buildAddAppointment() {


        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(10,50,50,50));

        //Adding HBox
        HBox hb = new HBox();


        //Adding GridPane
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(20,20,20,20));
        gridPane.setHgap(5);
        gridPane.setVgap(5);
        //Image
        ImageView image = new ImageView(new Image("C:\\Users\\Dell\\Desktop/USLFLOGO.png"));
        image.setFitHeight(50);
        image.setFitWidth(150);

        //Implementing Nodes for GridPane
        Label lblFullName = new Label("Tell us your name*");
        final TextField txtFullName = new TextField();
        Label lblAge = new Label("your age* ");
        final TextField txtAge = new TextField();
        Label lblSex = new Label("select your doctor* ");
        final ComboBox sexComboBox = new ComboBox();
        sexComboBox.getItems().addAll(
                "Internal Medicine, Dr Maroun Abi Assaf on Monday 12:30pm till 17:45pm",
                "Dr Charbel Gemayel Tuesday 14:20pm till 19:45pm",
                "Dr Marie Saade WednesDay 11:30am till 13:45pm",
                "Dr Ethan Williams Friday 8:00am till 15:45pm"
                
        );
        sexComboBox.setPromptText("select appoitment's doctor and date ");
        sexComboBox.setEditable(false);
        sexComboBox.setOnAction((Event ev) -> {
            gender =
                    sexComboBox.getSelectionModel().getSelectedItem().toString();
        });
        Label lblEmail = new Label("your email* ");
        final TextField txtEmail = new TextField();

        Label lblPhoneNumber = new Label("your number*");
        final TextField txtPhoneNumber = new TextField();
        


        Label lblComment = new Label("address*");
        final TextField textAreaComment = new TextField();
        Label lblMedicine = new Label("do you want to take an online consultation*");
        HBox paneForCheckBox = new HBox(20);
        paneForCheckBox.setPadding(new Insets(5, 5, 5, 5));
        CheckBox chkYes = new CheckBox("Yes");
        CheckBox chkNo = new CheckBox("No");

        paneForCheckBox.getChildren().addAll(chkYes, chkNo);
        HBox hbox = new HBox();
        hbox.setSpacing(10);

        Button btnViewAppointments= new Button("View Appointments");
        btnViewAppointments.setTextFill(Color.WHITE);
        btnViewAppointments.setPrefWidth(140);
        Button btnSubmit = new Button("Submit");
        btnSubmit.setTextFill(Color.WHITE);
        btnSubmit.setPrefWidth(120);
        Button btnBack = new Button("Back");
        btnBack.setTextFill(Color.WHITE);
        btnBack.setPrefWidth(120);
        btnBack.setOnAction(e->{
            HomePageClient hpc = new HomePageClient();

                Scene backhp = new Scene(hpc.buildClientHomePage(),1100,545);
                LoginPage.stage.setScene(backhp);
                backhp.getStylesheets().add(getClass().getResource("application.css").toExternalForm());



        });
        
        btnSubmit.setOnAction(e->{
        	System.out.println("inside button");
        	Database db = new Database();
        	db.addAppointment(txtFullName.getText(), txtAge.getText(),sexComboBox.getValue().toString() , txtEmail.getText(), txtPhoneNumber.getText(), true, textAreaComment.getText(), true);
        });
        hbox.getChildren().addAll(btnBack,btnSubmit,btnViewAppointments);
        final Label lblMessage = new Label("");


        lblFullName.setTextFill(Color.STEELBLUE);
        lblAge.setTextFill(Color.STEELBLUE);
        lblSex.setTextFill(Color.STEELBLUE);
        lblEmail.setTextFill(Color.STEELBLUE);

        lblPhoneNumber.setTextFill(Color.STEELBLUE);


        lblComment.setTextFill(Color.STEELBLUE);
        lblMedicine.setTextFill(Color.STEELBLUE);
        lblFullName.setFont(Font.font("Verdana", FontWeight.BOLD, 8));
        lblAge.setFont(Font.font("Verdana", FontWeight.BOLD, 8));
        lblSex.setFont(Font.font("Verdana", FontWeight.BOLD, 8));
        lblEmail.setFont(Font.font("Verdana", FontWeight.BOLD, 8));

        lblPhoneNumber.setFont(Font.font("Verdana", FontWeight.BOLD, 8));


        lblComment.setFont(Font.font("Verdana", FontWeight.BOLD, 8));
        lblMedicine.setFont(Font.font("Verdana", FontWeight.BOLD, 8));
        CheckBox chkrebatcha = new CheckBox();
        ImageView rep = new ImageView(new Image("C:\\\\Users\\\\Dell\\\\Desktop/rep.jpg"));
        rep.setFitHeight(20);
        rep.setFitWidth(20);
        Button btrebatcha = new Button("I'm not a Robot",rep);
        HBox rebatcha = new HBox();
        rebatcha.setSpacing(0);
        rebatcha.getChildren().addAll(chkrebatcha,btrebatcha);
        //Adding Nodes to GridPane layout
        gridPane.add(lblFullName, 0, 0);
        gridPane.add(txtFullName, 0, 1);
        gridPane.add(lblAge, 1, 0);
        gridPane.add(txtAge, 1, 1);
        gridPane.add(lblSex, 0,3);
        gridPane.add(sexComboBox, 0, 4);
        gridPane.add(lblEmail, 1, 3);
        gridPane.add(txtEmail, 1, 4);
        gridPane.add(lblPhoneNumber, 0,5);
        gridPane.add(txtPhoneNumber, 0, 6);
        gridPane.add(lblMedicine,1,5);
        gridPane.add(paneForCheckBox, 1, 6);
        gridPane.add(lblComment, 0, 7);
        gridPane.add(textAreaComment, 0, 8);
        gridPane.add(rebatcha, 0, 9);
        gridPane.add(hbox, 0,10);
      
        
        





        //Adding text and DropShadow effect to it
        Text text = new Text("\n\nThank you for using the online request form for an appointment at Clemenceau Medical Center outpatient clinics. This is a secure area.\n "
                + "The information you enter and submit is confidential.  "
                + "Your request cannot be processed unless all the below fields are completed. Our \n"
                + "Patient Service Coordinator will call you between 8h30 a.m. and 5h30 p.m. (excluding weekends and holidays), to collect additional     "
                + "\ninformation and process your request. FILL THE FORM BELOW TO REQUEST AN APPOINTMENT. Fields marked with * are required      \n\n\n");
        Text text1 = new Text("Add Appointment page");

        text1.setFont(Font.font("Verdana", FontWeight.BOLD, 18));
        text.setFont(Font.font("Verdana", FontWeight.NORMAL, 10));

        // text.setEffect(dropShadow);

        //Adding text to HBox
        VBox vb = new VBox();
        vb.getChildren().addAll(image,text,text1);


        //Add ID's to Nodes
        bp.setId("bp");
        gridPane.setId("root");
        btnSubmit.setId("btnLogin");
        btnBack.setId("btnLogin");
        btrebatcha.setId("Rep");
        btnViewAppointments.setId("btnLogin");
        text.setId("text1");
        text1.setId("text");
        lblMessage.setId("text");
        //Action for btnLogin
       


        //Add HBox and GridPane layout to BorderPane Layout
        bp.setTop(vb);
        bp.setCenter(gridPane);

        return bp;
    }
    public boolean UsernameValidation(String username1) {

        String patternn1234="^([a-zA-Z]*)\\s+([a-zA-Z ]*)$";
        Pattern pattern12 = Pattern.compile(patternn1234);

 

            Matcher     mt1 = pattern12.matcher(username1);
            if(mt1.find()) {
                return true;


                }
            else {
                return false;
            }

 

        


    }
}