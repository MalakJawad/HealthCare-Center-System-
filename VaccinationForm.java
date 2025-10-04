package application;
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

public class VaccinationForm  {
    String gender="";
    String dose="";

    public BorderPane getVaccinated() {
        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(10,50,50,50));

        //Adding HBox
        ImageView image = new ImageView(new Image("C:\\Users\\Dell\\Desktop/USLFLOGO.png"));
        image.setFitHeight(50);
        image.setFitWidth(150);
        HBox hb = new HBox();
        hb.setPadding(new Insets(20,20,20,30));

        //Adding GridPane
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(20,20,20,20));
        gridPane.setHgap(5);
        gridPane.setVgap(5);

        //Implementing Nodes for GridPane
        Label lblFullName = new Label("Full Name: ");
        final TextField txtFullName = new TextField();
        Label lblAge = new Label("Age: ");
        final TextField txtAge = new TextField();
        Label lblSex = new Label("Sex: ");
        final ComboBox sexComboBox = new ComboBox();
        sexComboBox.getItems().addAll(
                "Female",
                "Male",
                ""
        );
        sexComboBox.setPromptText("select an option");
        sexComboBox.setEditable(false);
        sexComboBox.setOnAction((Event ev) -> {
            gender =
                    sexComboBox.getSelectionModel().getSelectedItem().toString();
        });
        Label lblEmail = new Label("Email :");
        final TextField txtEmail = new TextField();
        Label lblConfirmEmail = new Label("Confirm Email Address :");
        final TextField txtConfirmEmail = new TextField();
        Label lblPhoneNumber = new Label("Phone Number :");
        final TextField txtPhoneNumber = new TextField();
        Label lblDate = new Label("Date :");
        DatePicker d = new DatePicker();
        Label lblDose = new Label("Dose :");
        final ComboBox doseComboBox = new ComboBox();
        doseComboBox.getItems().addAll(
                "0",
                "1",
                "2",
                "3"
        );
        doseComboBox.setPromptText("select your dose number");
        doseComboBox.setEditable(false);
        doseComboBox.setOnAction((Event ev) -> {
            dose =
                    doseComboBox.getSelectionModel().getSelectedItem().toString();
        });
        Label lblSuffer = new Label("Do you suffer from any of those :");
        VBox paneForCheckBoxes = new VBox(20);
        paneForCheckBoxes.setPadding(new Insets(5, 5, 5, 5));
        CheckBox chkPregnant = new CheckBox("Pregnant");
        CheckBox chkdiabetes = new CheckBox("Diabetes");
        CheckBox chkPressure = new CheckBox("High Blood Pressure");
        paneForCheckBoxes.getChildren().addAll(chkPregnant, chkdiabetes,chkPressure);
        Label lblComment = new Label("Comment: ");
        final TextArea textAreaComment = new TextArea ("");
        Label lblMedicine = new Label("Do you have a frequent medicine you take :");
        HBox paneForRadioButtons = new HBox(20);
        paneForRadioButtons.setPadding(new Insets(5, 5, 5, 5));
        RadioButton rdYes = new RadioButton("Yes");
        RadioButton rdNo = new RadioButton("No");

        paneForRadioButtons.getChildren().addAll(rdYes, rdNo);
        Button btnSubmit = new Button("Submit");
        Button btnBack = new Button("Back");
        btnBack.setOnAction(e->{
            HomePageClient hpc = new HomePageClient();

            Scene backhp = new Scene(hpc.buildClientHomePage(),1100,545);
            LoginPage.stage.setScene(backhp);
            backhp.getStylesheets().add(getClass().getResource("application.css").toExternalForm());



        });
        final Label lblMessage = new Label("");

        lblFullName.setTextFill(Color.STEELBLUE);
        lblAge.setTextFill(Color.STEELBLUE);
        lblSex.setTextFill(Color.STEELBLUE);
        lblEmail.setTextFill(Color.STEELBLUE);
        lblConfirmEmail.setTextFill(Color.STEELBLUE);
        lblPhoneNumber.setTextFill(Color.STEELBLUE);
        lblDate.setTextFill(Color.STEELBLUE);
        lblDose.setTextFill(Color.STEELBLUE);
        lblDate.setTextFill(Color.STEELBLUE);
        lblDose.setTextFill(Color.STEELBLUE);
        lblSuffer.setTextFill(Color.STEELBLUE);
        lblComment.setTextFill(Color.STEELBLUE);
        lblMedicine.setTextFill(Color.STEELBLUE);
        lblFullName.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblAge.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblSex.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblEmail.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblConfirmEmail.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblPhoneNumber.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblDate.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblDose.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblDate.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblDose.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblSuffer.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblComment.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        lblMedicine.setFont(Font.font("Verdana", FontWeight.BOLD, 10));

        //Adding Nodes to GridPane layout
        gridPane.add(lblFullName, 0, 0);
        gridPane.add(txtFullName, 0,1);
        gridPane.add(lblAge, 1,0);
        gridPane.add(txtAge, 1, 1);
        gridPane.add(lblSex, 0,2);
        gridPane.add(sexComboBox, 0,3);
        gridPane.add(lblEmail, 1, 2);
        gridPane.add(txtEmail, 1, 3);
        gridPane.add(lblConfirmEmail, 0, 4);
        gridPane.add(txtConfirmEmail, 0, 5);
        gridPane.add(lblPhoneNumber, 1,4);
        gridPane.add(txtPhoneNumber, 1, 5);
        gridPane.add(lblDate, 0, 6);
        gridPane.add(d, 0, 7);
        gridPane.add(lblDose, 1,6);
        gridPane.add(doseComboBox, 1, 7);
        gridPane.add(lblSuffer, 0, 8);
        gridPane.add(paneForCheckBoxes, 0,9);
        gridPane.add(lblMedicine,1,8);
        gridPane.add(paneForRadioButtons, 1, 9);
        gridPane.add(lblComment, 0, 10);
        gridPane.add(textAreaComment, 0, 11);
        gridPane.add(btnBack, 0,12);
        gridPane.add(btnSubmit, 1,12);









        //Adding text and DropShadow effect to it
        Text text = new Text("Olive View-Ocala Medical Center");
        Text text1 = new Text("\nVaccination page");
        text1.setFont(Font.font("Verdana", FontWeight.BOLD, 18));
        text.setFont(Font.font("Verdana", FontWeight.BOLD, 28));

        // text.setEffect(dropShadow);

        //Adding text to HBox
        VBox vb = new VBox();
        vb.getChildren().addAll(image,text1,lblMessage);
        hb.getChildren().addAll(vb);

        //Add ID's to Nodes
        bp.setId("bp");
        gridPane.setId("root");
        btnSubmit.setTextFill(Color.WHITE);
        btnSubmit.setPrefWidth(220);
        btnBack.setTextFill(Color.WHITE);
        btnBack.setPrefWidth(220);
        // btnSubmit.setPadding(new Insets(0,0,0,100));
        btnSubmit.setId("btnLogin");
        btnBack.setId("btnLogin");
        text.setId("text");
        text1.setId("text");
        lblMessage.setId("text");
        //Action for btnLogin
        btnSubmit.setOnAction(new EventHandler() {


            @Override
            public void handle(Event arg0) {
                // TODO Auto-generated method stub

            }
        });

        //Add HBox and GridPane layout to BorderPane Layout
        bp.setTop(hb);
        bp.setCenter(gridPane);

        return bp;

    }
}