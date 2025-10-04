package application;
import javafx.event.Event;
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
public class EmergencyCase  {


    String department="";


    public VBox buildEmergencyCase() {

        //Adding BorderPane
        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(10,50,50,50));
        //Adding GridPane
        GridPane gridPane = new GridPane();

        //Implementing Nodes for GridPane
        final TextField txtFullName = new TextField();
        txtFullName.setPromptText("Full Name");
        final ComboBox departmentComboBox = new ComboBox();
        departmentComboBox.getItems().addAll(
                "Internal Medicine",
                "Physiotherapy",
                "Ear Nose Throat diseases",
                "Neurology",
                "Cardioligist",
                "Dermatoligist",
                "Radiologist",
                "densit"
        );
        departmentComboBox.setPromptText("select department ");
        departmentComboBox.setEditable(false);
        departmentComboBox.setOnAction((Event ev) -> {
            department =
                    departmentComboBox.getSelectionModel().getSelectedItem().toString();
        });
        VBox grid = new VBox(30);
        Text txt1 = new Text("BOOKING A VISIT");
        txt1.setFill(Color.WHITE);
        txt1.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        final TextField txtPhoneNumber = new TextField();
        txtPhoneNumber.setPromptText("phone");
        DatePicker d = new DatePicker();
        d.setPromptText("mm/dd/yyyy");
        Button btnSend= new Button("Send ->");
        btnSend.setTextFill(Color.WHITE);
        btnSend.setPrefWidth(140);
        Button btnBack= new Button("<- Back");
        btnBack.setTextFill(Color.WHITE);
        btnBack.setPrefWidth(140);
        btnBack.setOnAction(e->{
            HomePageClient hpc = new HomePageClient();

            Scene backhp = new Scene(hpc.buildClientHomePage(),1100,545);
            LoginPage.stage.setScene(backhp);
            backhp.getStylesheets().add(getClass().getResource("application.css").toExternalForm());



        });
   
        
        //Adding Nodes to GridPane layout
        Text comment = new Text();
        comment.setFill(Color.WHITE);
        comment.setFont(Font.font("Verdana", FontWeight.NORMAL, 8));
        Text reuiredFiled = new Text("this field is required");
        reuiredFiled.setFill(Color.RED);

        grid.setPadding(new Insets(20,20,20,0));
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.add(txtFullName, 0, 1);
        gridPane.add(departmentComboBox, 1,1);
        gridPane.add(txtPhoneNumber, 0,2);
        gridPane.add(d, 1,2);
        gridPane.add(btnBack, 0, 3);
        gridPane.add(btnSend, 1, 3);
        gridPane.add(comment, 0, 4);
        btnSend.setOnAction(e->{
                if(txtFullName.getText().equals("")){
                    comment.setText("");
                    txtFullName.setPromptText(reuiredFiled.getText());
                    txtFullName.setStyle("-fx-border-width: 1px;-fx-border-color: red;");
                }if(txtPhoneNumber.getText().equals("")){
                    comment.setText("");
                    txtPhoneNumber.setPromptText(reuiredFiled.getText());
                    txtPhoneNumber.setStyle("-fx-border-width: 1px;-fx-border-color: red;");
                }if(!txtFullName.getText().equals("") && !txtPhoneNumber.getText().equals("")){
                	System.out.println("inside button");
                	Database db = new Database();
                	db.addEmergency(txtFullName.getText(),departmentComboBox.getValue().toString() , txtPhoneNumber.getText(), d.getValue().toString());
                    comment.setText("Your urgent message is sent successfully");
                    comment.setFill(Color.GREEN);
                }

        });
        grid.getChildren().addAll(txt1,gridPane);
        Text text1 = new Text("Emergency Appointment ");
        text1.setFont(Font.font("Verdana", FontWeight.BOLD, 18));
        //Send Button On Action

        // Adding Working Time section
        Text txt2 = new Text("WORKING TIME\n");
        Text time1 = new Text("Monday-Friday   -   8:00-19:00");
        Text line1 = new Text("____________________");
        Text time2 = new Text("Saturday        -   9:30-19:30");
        Text line2 = new Text("____________________");
        Text time3 = new Text("Sunday          -   9:30-17:30");
        Text line3 = new Text("____________________");

        txt2.setFill(Color.WHITE);
        txt2.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        time1.setFill(Color.WHITE);
        time1.setFont(Font.font("Verdana", FontWeight.NORMAL, 13));
        time2.setFill(Color.WHITE);
        time2.setFont(Font.font("Verdana", FontWeight.NORMAL, 13));
        time3.setFill(Color.WHITE);
        time3.setFont(Font.font("Verdana", FontWeight.NORMAL, 13));
        line1.setFill(Color.WHITE);
        line2.setFill(Color.WHITE);
        line3.setFill(Color.WHITE);
        line1.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        line2.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        line3.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        VBox workingTime = new VBox(10);
        workingTime.setPadding(new Insets(20,20,20,20));
        workingTime.getChildren().addAll(txt2,time1,line1,time2,line2,time3,line3);

        //Adding Doctors Time
        Text txt3 = new Text("DOCTORS TIMETABLE\n");
        Text txt4 = new Text("here you can check the list\nof the our doctors with their\navailability time");
        txt3.setFill(Color.WHITE);
        txt3.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
        txt4.setFill(Color.WHITE);
        txt4.setFont(Font.font("Verdana", FontWeight.NORMAL, 13));
        Button btnViewTable = new Button("View Full TimeTable ->");
        btnViewTable.setTextFill(Color.WHITE);
        btnViewTable.setPrefWidth(120);

        Doctor doctor = new Doctor();
        Scene newScene3 = new Scene(doctor.getDoctorList(),1000, 800);
        btnViewTable.setOnAction(e->{
            LoginPage.stage.setScene(newScene3);

        });
        VBox doctors = new VBox(30);
        doctors.setPadding(new Insets(20,20,20,20));
        doctors.getChildren().addAll(txt3,txt4,btnViewTable);

        // Adding the 3 content into a HBox
        HBox content = new HBox(30);
        content.setPadding(new Insets(10));

        bp.setCenter(grid);
        content.getChildren().addAll(workingTime,doctors,bp);
        //Full Content
        ImageView image = new ImageView(new Image("C:\\Users\\Dell\\Desktop\\imagesProgramming/form.jpg"));
        image.setFitWidth(1020);
        VBox all = new VBox();
        all.getChildren().addAll(image,content);
        //Add ID's to Nodes

        content.setId("bp2");
        grid.setId("bp2");
        btnSend.setTextFill(Color.GREY);
        btnBack.setTextFill(Color.GREY);
        btnSend.setId("btnTable");
        btnBack.setId("btnTable");
        btnViewTable.setTextFill(Color.GREY);
        btnViewTable.setPrefWidth(170);
        btnViewTable.setId("btnTable");
        text1.setId("text");


        return all;
    }
}